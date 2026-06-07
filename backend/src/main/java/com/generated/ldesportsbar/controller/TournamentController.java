package com.generated.ldesportsbar.controller;

import com.generated.ldesportsbar.logging.AppLogMessages;
import com.generated.ldesportsbar.model.tournament.*;
import com.generated.ldesportsbar.model.tournament.dto.*;
import com.generated.ldesportsbar.service.tournament.TournamentService;
import jakarta.validation.Valid;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/tournaments", "/tournaments"})
public class TournamentController {
  private static final Logger log = LoggerFactory.getLogger(TournamentController.class);

  private final TournamentService tournamentService;

  public TournamentController(TournamentService tournamentService) {
    this.tournamentService = tournamentService;
  }

  @GetMapping
  public ResponseEntity<List<Tournament>> getAllTournaments() {
    log.info(AppLogMessages.OVERVIEW_REQUESTED + " - tournaments list");
    return ResponseEntity.ok(tournamentService.getAllTournaments());
  }

  @GetMapping("/stats")
  public ResponseEntity<TournamentStatsResponse> getStats() {
    return ResponseEntity.ok(tournamentService.getStats());
  }

  @GetMapping("/{id}")
  public ResponseEntity<Tournament> getTournamentById(@PathVariable Long id) {
    return tournamentService.getTournamentById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  public ResponseEntity<Tournament> createTournament(@Valid @RequestBody CreateTournamentRequest request) {
    Tournament tournament = tournamentService.createTournament(request);
    return ResponseEntity.ok(tournament);
  }

  @PostMapping("/{id}/publish")
  public ResponseEntity<Tournament> publishTournament(@PathVariable Long id) {
    Tournament tournament = tournamentService.publishTournament(id);
    return ResponseEntity.ok(tournament);
  }

  @GetMapping("/{id}/registrations")
  public ResponseEntity<List<Registration>> getRegistrations(@PathVariable Long id) {
    return ResponseEntity.ok(tournamentService.getRegistrationsByTournament(id));
  }

  @GetMapping("/{id}/teams")
  public ResponseEntity<List<Team>> getTeams(@PathVariable Long id) {
    return ResponseEntity.ok(tournamentService.getTeamsByTournament(id));
  }

  @PostMapping("/register/individual")
  public ResponseEntity<Registration> registerIndividual(@Valid @RequestBody IndividualRegistrationRequest request) {
    Registration registration = tournamentService.registerIndividual(request);
    return ResponseEntity.ok(registration);
  }

  @PostMapping("/register/team")
  public ResponseEntity<Team> registerTeam(@Valid @RequestBody TeamRegistrationRequest request) {
    Team team = tournamentService.registerTeam(request);
    return ResponseEntity.ok(team);
  }

  @PostMapping("/{id}/draw")
  public ResponseEntity<List<MatchGroup>> performRandomDraw(@PathVariable Long id) {
    List<MatchGroup> groups = tournamentService.performRandomDraw(id);
    return ResponseEntity.ok(groups);
  }

  @GetMapping("/{id}/groups")
  public ResponseEntity<List<MatchGroup>> getGroups(@PathVariable Long id) {
    return ResponseEntity.ok(tournamentService.getGroupsByTournament(id));
  }

  @GetMapping("/{id}/matches")
  public ResponseEntity<List<Match>> getMatches(@PathVariable Long id) {
    return ResponseEntity.ok(tournamentService.getMatchesByTournament(id));
  }

  @PostMapping("/matches/{matchId}/result")
  public ResponseEntity<MatchResult> recordMatchResult(
      @PathVariable Long matchId,
      @Valid @RequestBody RecordMatchResultRequest request) {
    MatchResult result = tournamentService.recordMatchResult(matchId, request);
    return ResponseEntity.ok(result);
  }
}
