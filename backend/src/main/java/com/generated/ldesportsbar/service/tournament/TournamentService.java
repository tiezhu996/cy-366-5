package com.generated.ldesportsbar.service.tournament;

import com.generated.ldesportsbar.exception.ApiException;
import com.generated.ldesportsbar.mapper.*;
import com.generated.ldesportsbar.model.tournament.*;
import com.generated.ldesportsbar.model.tournament.dto.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TournamentService {
  private static final Logger log = LoggerFactory.getLogger(TournamentService.class);
  private static final String TOURNAMENT_MODULE = "赛事报名与战队管理";

  private final TournamentMapper tournamentMapper;
  private final TeamMapper teamMapper;
  private final RegistrationMapper registrationMapper;
  private final MatchGroupMapper matchGroupMapper;
  private final MatchMapper matchMapper;
  private final OperationRecordSyncService operationRecordSyncService;

  public TournamentService(TournamentMapper tournamentMapper, TeamMapper teamMapper,
                           RegistrationMapper registrationMapper, MatchGroupMapper matchGroupMapper,
                           MatchMapper matchMapper, OperationRecordSyncService operationRecordSyncService) {
    this.tournamentMapper = tournamentMapper;
    this.teamMapper = teamMapper;
    this.registrationMapper = registrationMapper;
    this.matchGroupMapper = matchGroupMapper;
    this.matchMapper = matchMapper;
    this.operationRecordSyncService = operationRecordSyncService;
  }

  @Transactional
  public Tournament createTournament(CreateTournamentRequest request) {
    if (request.getRegistrationDeadline().isAfter(request.getStartTime())) {
      throw new ApiException("报名截止时间必须早于比赛开始时间");
    }

    Tournament tournament = new Tournament();
    tournament.setName(request.getName());
    tournament.setGameType(request.getGameType());
    tournament.setDescription(request.getDescription());
    tournament.setStoreId(request.getStoreId());
    tournament.setStoreName(request.getStoreName());
    tournament.setParticipationMode(ParticipationMode.valueOf(request.getParticipationMode()));
    tournament.setRegistrationDeadline(request.getRegistrationDeadline());
    tournament.setStartTime(request.getStartTime());
    tournament.setEndTime(request.getEndTime());
    tournament.setMaxParticipants(request.getMaxParticipants());
    tournament.setMinTeamSize(request.getMinTeamSize());
    tournament.setMaxTeamSize(request.getMaxTeamSize());
    tournament.setPrizePool(request.getPrizePool());
    tournament.setStatus(TournamentStatus.DRAFT);

    tournamentMapper.insert(tournament);
    log.info("Tournament created: id={}, name={}", tournament.getId(), tournament.getName());
    syncOperationRecord();
    return tournament;
  }

  @Transactional
  public Tournament publishTournament(Long tournamentId) {
    Tournament tournament = tournamentMapper.findById(tournamentId)
        .orElseThrow(() -> new ApiException("赛事不存在"));

    if (tournament.getStatus() != TournamentStatus.DRAFT) {
      throw new ApiException("只有草稿状态的赛事可以发布");
    }

    tournament.setStatus(TournamentStatus.PUBLISHED);
    tournamentMapper.update(tournament);

    if (LocalDateTime.now().isBefore(tournament.getRegistrationDeadline())) {
      tournament.setStatus(TournamentStatus.REGISTRATION_OPEN);
      tournamentMapper.update(tournament);
    }

    log.info("Tournament published: id={}, name={}", tournamentId, tournament.getName());
    syncOperationRecord();
    return tournament;
  }

  @Transactional
  public Registration registerIndividual(IndividualRegistrationRequest request) {
    Tournament tournament = tournamentMapper.findById(request.getTournamentId())
        .orElseThrow(() -> new ApiException("赛事不存在"));

    if (tournament.getParticipationMode() == ParticipationMode.TEAM) {
      throw new ApiException("该赛事仅支持战队报名");
    }

    validateRegistrationOpen(tournament);
    checkDuplicateRegistration(request.getTournamentId(), request.getPlayerId());
    checkMaxParticipants(tournament);

    Registration registration = new Registration();
    registration.setTournamentId(request.getTournamentId());
    registration.setRegistrationType(RegistrationType.INDIVIDUAL);
    registration.setPlayerId(request.getPlayerId());
    registration.setPlayerName(request.getPlayerName());
    registration.setStatus(RegistrationStatus.REGISTERED);

    registrationMapper.insert(registration);
    log.info("Individual registration: tournamentId={}, playerId={}", request.getTournamentId(), request.getPlayerId());
    syncOperationRecord();
    return registration;
  }

  @Transactional
  public Team registerTeam(TeamRegistrationRequest request) {
    Tournament tournament = tournamentMapper.findById(request.getTournamentId())
        .orElseThrow(() -> new ApiException("赛事不存在"));

    if (tournament.getParticipationMode() == ParticipationMode.INDIVIDUAL) {
      throw new ApiException("该赛事仅支持个人报名");
    }

    validateRegistrationOpen(tournament);
    checkDuplicateRegistration(request.getTournamentId(), request.getCaptainId());
    checkMaxParticipants(tournament);

    int totalMembers = request.getMembers().size() + 1;
    if (totalMembers < tournament.getMinTeamSize() || totalMembers > tournament.getMaxTeamSize()) {
      throw new ApiException(String.format("战队人数必须在 %d 到 %d 人之间",
          tournament.getMinTeamSize(), tournament.getMaxTeamSize()));
    }

    Team team = new Team();
    team.setName(request.getTeamName());
    team.setCaptainId(request.getCaptainId());
    team.setTournamentId(request.getTournamentId());
    teamMapper.insert(team);

    TeamMember captain = new TeamMember();
    captain.setTeamId(team.getId());
    captain.setPlayerId(request.getCaptainId());
    captain.setPlayerName(request.getCaptainName());
    captain.setIsCaptain(true);
    teamMapper.insertMember(captain);

    for (TeamMemberRequest memberReq : request.getMembers()) {
      checkDuplicateRegistration(request.getTournamentId(), memberReq.getPlayerId());
      TeamMember member = new TeamMember();
      member.setTeamId(team.getId());
      member.setPlayerId(memberReq.getPlayerId());
      member.setPlayerName(memberReq.getPlayerName());
      member.setIsCaptain(false);
      teamMapper.insertMember(member);

      Registration memberReg = new Registration();
      memberReg.setTournamentId(request.getTournamentId());
      memberReg.setRegistrationType(RegistrationType.TEAM);
      memberReg.setPlayerId(memberReq.getPlayerId());
      memberReg.setPlayerName(memberReq.getPlayerName());
      memberReg.setTeamId(team.getId());
      memberReg.setStatus(RegistrationStatus.REGISTERED);
      registrationMapper.insert(memberReg);
    }

    Registration captainReg = new Registration();
    captainReg.setTournamentId(request.getTournamentId());
    captainReg.setRegistrationType(RegistrationType.TEAM);
    captainReg.setPlayerId(request.getCaptainId());
    captainReg.setPlayerName(request.getCaptainName());
    captainReg.setTeamId(team.getId());
    captainReg.setStatus(RegistrationStatus.REGISTERED);
    registrationMapper.insert(captainReg);

    log.info("Team registration: tournamentId={}, teamId={}, teamName={}",
        request.getTournamentId(), team.getId(), team.getName());
    syncOperationRecord();
    return team;
  }

  @Transactional
  public List<MatchGroup> performRandomDraw(Long tournamentId) {
    Tournament tournament = tournamentMapper.findById(tournamentId)
        .orElseThrow(() -> new ApiException("赛事不存在"));

    if (tournament.getStatus() != TournamentStatus.REGISTRATION_OPEN &&
        tournament.getStatus() != TournamentStatus.REGISTRATION_CLOSED) {
      throw new ApiException("赛事状态不允许抽签");
    }

    tournament.setStatus(TournamentStatus.GROUPING);
    tournamentMapper.update(tournament);

    matchGroupMapper.deleteByTournamentId(tournamentId);

    List<Registration> registrations = registrationMapper.findByTournamentId(tournamentId);
    if (registrations.isEmpty()) {
      throw new ApiException("没有报名记录，无法进行抽签");
    }

    List<Participant> participants = collectParticipants(registrations);
    Collections.shuffle(participants, new Random(System.currentTimeMillis()));

    int groupCount = calculateGroupCount(participants.size());
    List<MatchGroup> groups = new ArrayList<>();

    for (int i = 0; i < groupCount; i++) {
      MatchGroup group = new MatchGroup();
      group.setTournamentId(tournamentId);
      group.setGroupName(String.format("%c组", (char) ('A' + i)));
      matchGroupMapper.insert(group);
      groups.add(group);
    }

    for (int i = 0; i < participants.size(); i++) {
      Participant p = participants.get(i);
      MatchGroupMember member = new MatchGroupMember();
      member.setGroupId(groups.get(i % groupCount).getId());
      member.setParticipantType(p.type());
      member.setParticipantId(p.id());
      member.setParticipantName(p.name());
      member.setSeed((i / groupCount) + 1);
      matchGroupMapper.insertMember(member);
    }

    tournament.setStatus(TournamentStatus.IN_PROGRESS);
    tournamentMapper.update(tournament);

    generateInitialMatches(tournamentId, groups);

    log.info("Random draw completed: tournamentId={}, groupCount={}, participantCount={}",
        tournamentId, groupCount, participants.size());
    syncOperationRecord();

    return matchGroupMapper.findByTournamentId(tournamentId);
  }

  @Transactional
  public MatchResult recordMatchResult(Long matchId, RecordMatchResultRequest request) {
    Match match = matchMapper.findById(matchId)
        .orElseThrow(() -> new ApiException("比赛不存在"));

    if (match.getStatus() == MatchStatus.COMPLETED) {
      throw new ApiException("该比赛已记录结果");
    }

    MatchResult result = new MatchResult();
    result.setMatchId(matchId);
    result.setWinnerType(request.getWinnerType());
    result.setWinnerId(request.getWinnerId());
    result.setWinnerName(request.getWinnerName());
    result.setLoserType(request.getLoserType());
    result.setLoserId(request.getLoserId());
    result.setLoserName(request.getLoserName());
    result.setScoreWinner(request.getScoreWinner());
    result.setScoreLoser(request.getScoreLoser());
    result.setMatchDetails(request.getMatchDetails());
    matchMapper.insertResult(result);

    match.setStatus(MatchStatus.COMPLETED);
    matchMapper.updateStatus(matchId, MatchStatus.COMPLETED);

    log.info("Match result recorded: matchId={}, winner={}, score={}-{}",
        matchId, request.getWinnerName(), request.getScoreWinner(), request.getScoreLoser());
    syncOperationRecord();

    return result;
  }

  private void validateRegistrationOpen(Tournament tournament) {
    if (tournament.getStatus() != TournamentStatus.REGISTRATION_OPEN &&
        tournament.getStatus() != TournamentStatus.PUBLISHED) {
      throw new ApiException("赛事报名未开启或已结束");
    }
    if (LocalDateTime.now().isAfter(tournament.getRegistrationDeadline())) {
      tournament.setStatus(TournamentStatus.REGISTRATION_CLOSED);
      tournamentMapper.update(tournament);
      throw new ApiException("报名已截止");
    }
  }

  private void checkDuplicateRegistration(Long tournamentId, Long playerId) {
    if (registrationMapper.findByTournamentAndPlayer(tournamentId, playerId).isPresent()) {
      throw new ApiException("该玩家已报名此赛事");
    }
  }

  private void checkMaxParticipants(Tournament tournament) {
    if (tournament.getMaxParticipants() > 0) {
      long currentCount = registrationMapper.countByTournamentId(tournament.getId());
      if (currentCount >= tournament.getMaxParticipants()) {
        throw new ApiException("参赛人数已达上限");
      }
    }
  }

  private List<Participant> collectParticipants(List<Registration> registrations) {
    Map<Long, List<Registration>> teamMap = registrations.stream()
        .filter(r -> r.getRegistrationType() == RegistrationType.TEAM && r.getTeamId() != null)
        .collect(Collectors.groupingBy(Registration::getTeamId));

    Set<Long> processedTeams = new HashSet<>();
    List<Participant> participants = new ArrayList<>();

    for (Registration reg : registrations) {
      if (reg.getRegistrationType() == RegistrationType.INDIVIDUAL) {
        participants.add(new Participant("INDIVIDUAL", reg.getPlayerId(), reg.getPlayerName()));
      } else if (reg.getTeamId() != null && !processedTeams.contains(reg.getTeamId())) {
        processedTeams.add(reg.getTeamId());
        Team team = teamMapper.findById(reg.getTeamId()).orElse(null);
        if (team != null) {
          participants.add(new Participant("TEAM", team.getId(), team.getName()));
        }
      }
    }

    return participants;
  }

  private int calculateGroupCount(int participantCount) {
    if (participantCount <= 4) return 1;
    if (participantCount <= 8) return 2;
    if (participantCount <= 16) return 4;
    if (participantCount <= 32) return 8;
    return 16;
  }

  private void generateInitialMatches(Long tournamentId, List<MatchGroup> groups) {
    for (MatchGroup group : groups) {
      List<MatchGroupMember> members = group.getMembers();
      if (members == null || members.size() < 2) continue;

      for (int i = 0; i < members.size(); i++) {
        for (int j = i + 1; j < members.size(); j++) {
          Match match = new Match();
          match.setTournamentId(tournamentId);
          match.setGroupId(group.getId());
          match.setMatchRound(group.getGroupName() + " 小组赛");
          match.setParticipant1Type(members.get(i).getParticipantType());
          match.setParticipant1Id(members.get(i).getParticipantId());
          match.setParticipant1Name(members.get(i).getParticipantName());
          match.setParticipant2Type(members.get(j).getParticipantType());
          match.setParticipant2Id(members.get(j).getParticipantId());
          match.setParticipant2Name(members.get(j).getParticipantName());
          match.setStatus(MatchStatus.SCHEDULED);
          matchMapper.insert(match);
        }
      }
    }
  }

  private void syncOperationRecord() {
    try {
      long totalReg = registrationMapper.countAll();
      long totalTeams = teamMapper.countAll();
      long totalMatches = matchMapper.countAll();
      String status = "可用";
      String metric = String.format("%d 报名 / %d 战队 / %d 比赛", totalReg, totalTeams, totalMatches);
      operationRecordSyncService.syncRecord(TOURNAMENT_MODULE, status, metric);
    } catch (Exception e) {
      log.warn("Failed to sync operation record: {}", e.getMessage());
    }
  }

  public TournamentStatsResponse getStats() {
    return new TournamentStatsResponse(
        tournamentMapper.countAll(),
        tournamentMapper.countByStatus(TournamentStatus.PUBLISHED),
        tournamentMapper.countByStatus(TournamentStatus.IN_PROGRESS),
        tournamentMapper.countByStatus(TournamentStatus.COMPLETED),
        registrationMapper.countAll(),
        teamMapper.countAll(),
        matchMapper.countAll()
    );
  }

  public List<Tournament> getAllTournaments() {
    return tournamentMapper.findAll();
  }

  public Optional<Tournament> getTournamentById(Long id) {
    return tournamentMapper.findById(id);
  }

  public List<Registration> getRegistrationsByTournament(Long tournamentId) {
    return registrationMapper.findByTournamentId(tournamentId);
  }

  public List<Team> getTeamsByTournament(Long tournamentId) {
    return teamMapper.findByTournamentId(tournamentId);
  }

  public List<MatchGroup> getGroupsByTournament(Long tournamentId) {
    return matchGroupMapper.findByTournamentId(tournamentId);
  }

  public List<Match> getMatchesByTournament(Long tournamentId) {
    return matchMapper.findByTournamentId(tournamentId);
  }

  private record Participant(String type, Long id, String name) {}
}
