package com.generated.ldesportsbar.model.tournament.dto;

public class TournamentStatsResponse {
  private Long totalTournaments;
  private Long publishedTournaments;
  private Long ongoingTournaments;
  private Long completedTournaments;
  private Long totalRegistrations;
  private Long totalTeams;
  private Long totalMatches;

  public TournamentStatsResponse() {
  }

  public TournamentStatsResponse(Long totalTournaments, Long publishedTournaments, Long ongoingTournaments,
      Long completedTournaments, Long totalRegistrations, Long totalTeams, Long totalMatches) {
    this.totalTournaments = totalTournaments;
    this.publishedTournaments = publishedTournaments;
    this.ongoingTournaments = ongoingTournaments;
    this.completedTournaments = completedTournaments;
    this.totalRegistrations = totalRegistrations;
    this.totalTeams = totalTeams;
    this.totalMatches = totalMatches;
  }

  public Long getTotalTournaments() { return totalTournaments; }
  public void setTotalTournaments(Long totalTournaments) { this.totalTournaments = totalTournaments; }
  public Long getPublishedTournaments() { return publishedTournaments; }
  public void setPublishedTournaments(Long publishedTournaments) { this.publishedTournaments = publishedTournaments; }
  public Long getOngoingTournaments() { return ongoingTournaments; }
  public void setOngoingTournaments(Long ongoingTournaments) { this.ongoingTournaments = ongoingTournaments; }
  public Long getCompletedTournaments() { return completedTournaments; }
  public void setCompletedTournaments(Long completedTournaments) { this.completedTournaments = completedTournaments; }
  public Long getTotalRegistrations() { return totalRegistrations; }
  public void setTotalRegistrations(Long totalRegistrations) { this.totalRegistrations = totalRegistrations; }
  public Long getTotalTeams() { return totalTeams; }
  public void setTotalTeams(Long totalTeams) { this.totalTeams = totalTeams; }
  public Long getTotalMatches() { return totalMatches; }
  public void setTotalMatches(Long totalMatches) { this.totalMatches = totalMatches; }
}
