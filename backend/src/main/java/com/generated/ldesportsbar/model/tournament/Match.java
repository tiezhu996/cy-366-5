package com.generated.ldesportsbar.model.tournament;

import java.time.LocalDateTime;

public class Match {
  private Long id;
  private Long tournamentId;
  private Long groupId;
  private String matchRound;
  private String participant1Type;
  private Long participant1Id;
  private String participant1Name;
  private String participant2Type;
  private Long participant2Id;
  private String participant2Name;
  private LocalDateTime matchTime;
  private MatchStatus status;
  private Integer bestOf;
  private LocalDateTime createdAt;
  private MatchResult result;

  public Match() {
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getTournamentId() { return tournamentId; }
  public void setTournamentId(Long tournamentId) { this.tournamentId = tournamentId; }
  public Long getGroupId() { return groupId; }
  public void setGroupId(Long groupId) { this.groupId = groupId; }
  public String getMatchRound() { return matchRound; }
  public void setMatchRound(String matchRound) { this.matchRound = matchRound; }
  public String getParticipant1Type() { return participant1Type; }
  public void setParticipant1Type(String participant1Type) { this.participant1Type = participant1Type; }
  public Long getParticipant1Id() { return participant1Id; }
  public void setParticipant1Id(Long participant1Id) { this.participant1Id = participant1Id; }
  public String getParticipant1Name() { return participant1Name; }
  public void setParticipant1Name(String participant1Name) { this.participant1Name = participant1Name; }
  public String getParticipant2Type() { return participant2Type; }
  public void setParticipant2Type(String participant2Type) { this.participant2Type = participant2Type; }
  public Long getParticipant2Id() { return participant2Id; }
  public void setParticipant2Id(Long participant2Id) { this.participant2Id = participant2Id; }
  public String getParticipant2Name() { return participant2Name; }
  public void setParticipant2Name(String participant2Name) { this.participant2Name = participant2Name; }
  public LocalDateTime getMatchTime() { return matchTime; }
  public void setMatchTime(LocalDateTime matchTime) { this.matchTime = matchTime; }
  public MatchStatus getStatus() { return status; }
  public void setStatus(MatchStatus status) { this.status = status; }
  public Integer getBestOf() { return bestOf; }
  public void setBestOf(Integer bestOf) { this.bestOf = bestOf; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public MatchResult getResult() { return result; }
  public void setResult(MatchResult result) { this.result = result; }
}
