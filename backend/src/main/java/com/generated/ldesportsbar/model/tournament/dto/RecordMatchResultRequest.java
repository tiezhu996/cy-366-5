package com.generated.ldesportsbar.model.tournament.dto;

import jakarta.validation.constraints.NotNull;

public class RecordMatchResultRequest {
  @NotNull(message = "获胜方ID不能为空")
  private Long winnerId;

  @NotNull(message = "获胜方类型不能为空")
  private String winnerType;

  private String winnerName;

  @NotNull(message = "失败方ID不能为空")
  private Long loserId;

  @NotNull(message = "失败方类型不能为空")
  private String loserType;

  private String loserName;

  @NotNull(message = "获胜方得分不能为空")
  private Integer scoreWinner;

  @NotNull(message = "失败方得分不能为空")
  private Integer scoreLoser;

  private String matchDetails;

  public Long getWinnerId() { return winnerId; }
  public void setWinnerId(Long winnerId) { this.winnerId = winnerId; }
  public String getWinnerType() { return winnerType; }
  public void setWinnerType(String winnerType) { this.winnerType = winnerType; }
  public String getWinnerName() { return winnerName; }
  public void setWinnerName(String winnerName) { this.winnerName = winnerName; }
  public Long getLoserId() { return loserId; }
  public void setLoserId(Long loserId) { this.loserId = loserId; }
  public String getLoserType() { return loserType; }
  public void setLoserType(String loserType) { this.loserType = loserType; }
  public String getLoserName() { return loserName; }
  public void setLoserName(String loserName) { this.loserName = loserName; }
  public Integer getScoreWinner() { return scoreWinner; }
  public void setScoreWinner(Integer scoreWinner) { this.scoreWinner = scoreWinner; }
  public Integer getScoreLoser() { return scoreLoser; }
  public void setScoreLoser(Integer scoreLoser) { this.scoreLoser = scoreLoser; }
  public String getMatchDetails() { return matchDetails; }
  public void setMatchDetails(String matchDetails) { this.matchDetails = matchDetails; }
}
