package com.generated.ldesportsbar.model.tournament;

import java.time.LocalDateTime;

public class TeamMember {
  private Long id;
  private Long teamId;
  private Long playerId;
  private String playerName;
  private Boolean isCaptain;
  private LocalDateTime joinedAt;

  public TeamMember() {
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getTeamId() { return teamId; }
  public void setTeamId(Long teamId) { this.teamId = teamId; }
  public Long getPlayerId() { return playerId; }
  public void setPlayerId(Long playerId) { this.playerId = playerId; }
  public String getPlayerName() { return playerName; }
  public void setPlayerName(String playerName) { this.playerName = playerName; }
  public Boolean getIsCaptain() { return isCaptain; }
  public void setIsCaptain(Boolean isCaptain) { this.isCaptain = isCaptain; }
  public LocalDateTime getJoinedAt() { return joinedAt; }
  public void setJoinedAt(LocalDateTime joinedAt) { this.joinedAt = joinedAt; }
}
