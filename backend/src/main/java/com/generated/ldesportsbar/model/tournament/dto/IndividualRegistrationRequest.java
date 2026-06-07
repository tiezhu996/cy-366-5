package com.generated.ldesportsbar.model.tournament.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class IndividualRegistrationRequest {
  @NotNull(message = "赛事ID不能为空")
  private Long tournamentId;

  @NotNull(message = "玩家ID不能为空")
  private Long playerId;

  @NotBlank(message = "玩家名称不能为空")
  private String playerName;

  public Long getTournamentId() { return tournamentId; }
  public void setTournamentId(Long tournamentId) { this.tournamentId = tournamentId; }
  public Long getPlayerId() { return playerId; }
  public void setPlayerId(Long playerId) { this.playerId = playerId; }
  public String getPlayerName() { return playerName; }
  public void setPlayerName(String playerName) { this.playerName = playerName; }
}
