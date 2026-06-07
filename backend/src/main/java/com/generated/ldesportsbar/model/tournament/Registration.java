package com.generated.ldesportsbar.model.tournament;

import java.time.LocalDateTime;

public class Registration {
  private Long id;
  private Long tournamentId;
  private RegistrationType registrationType;
  private Long playerId;
  private String playerName;
  private Long teamId;
  private RegistrationStatus status;
  private LocalDateTime registeredAt;

  public Registration() {
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getTournamentId() { return tournamentId; }
  public void setTournamentId(Long tournamentId) { this.tournamentId = tournamentId; }
  public RegistrationType getRegistrationType() { return registrationType; }
  public void setRegistrationType(RegistrationType registrationType) { this.registrationType = registrationType; }
  public Long getPlayerId() { return playerId; }
  public void setPlayerId(Long playerId) { this.playerId = playerId; }
  public String getPlayerName() { return playerName; }
  public void setPlayerName(String playerName) { this.playerName = playerName; }
  public Long getTeamId() { return teamId; }
  public void setTeamId(Long teamId) { this.teamId = teamId; }
  public RegistrationStatus getStatus() { return status; }
  public void setStatus(RegistrationStatus status) { this.status = status; }
  public LocalDateTime getRegisteredAt() { return registeredAt; }
  public void setRegisteredAt(LocalDateTime registeredAt) { this.registeredAt = registeredAt; }
}
