package com.generated.ldesportsbar.model.tournament;

import java.time.LocalDateTime;

public class MatchResult {
  private Long id;
  private Long matchId;
  private String winnerType;
  private Long winnerId;
  private String winnerName;
  private String loserType;
  private Long loserId;
  private String loserName;
  private Integer scoreWinner;
  private Integer scoreLoser;
  private String matchDetails;
  private LocalDateTime completedAt;

  public MatchResult() {
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getMatchId() { return matchId; }
  public void setMatchId(Long matchId) { this.matchId = matchId; }
  public String getWinnerType() { return winnerType; }
  public void setWinnerType(String winnerType) { this.winnerType = winnerType; }
  public Long getWinnerId() { return winnerId; }
  public void setWinnerId(Long winnerId) { this.winnerId = winnerId; }
  public String getWinnerName() { return winnerName; }
  public void setWinnerName(String winnerName) { this.winnerName = winnerName; }
  public String getLoserType() { return loserType; }
  public void setLoserType(String loserType) { this.loserType = loserType; }
  public Long getLoserId() { return loserId; }
  public void setLoserId(Long loserId) { this.loserId = loserId; }
  public String getLoserName() { return loserName; }
  public void setLoserName(String loserName) { this.loserName = loserName; }
  public Integer getScoreWinner() { return scoreWinner; }
  public void setScoreWinner(Integer scoreWinner) { this.scoreWinner = scoreWinner; }
  public Integer getScoreLoser() { return scoreLoser; }
  public void setScoreLoser(Integer scoreLoser) { this.scoreLoser = scoreLoser; }
  public String getMatchDetails() { return matchDetails; }
  public void setMatchDetails(String matchDetails) { this.matchDetails = matchDetails; }
  public LocalDateTime getCompletedAt() { return completedAt; }
  public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }
}
