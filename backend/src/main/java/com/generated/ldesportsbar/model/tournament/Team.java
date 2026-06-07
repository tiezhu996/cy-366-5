package com.generated.ldesportsbar.model.tournament;

import java.time.LocalDateTime;
import java.util.List;

public class Team {
  private Long id;
  private String name;
  private String logoUrl;
  private Long captainId;
  private Long tournamentId;
  private LocalDateTime createdAt;
  private List<TeamMember> members;

  public Team() {
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getLogoUrl() { return logoUrl; }
  public void setLogoUrl(String logoUrl) { this.logoUrl = logoUrl; }
  public Long getCaptainId() { return captainId; }
  public void setCaptainId(Long captainId) { this.captainId = captainId; }
  public Long getTournamentId() { return tournamentId; }
  public void setTournamentId(Long tournamentId) { this.tournamentId = tournamentId; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public List<TeamMember> getMembers() { return members; }
  public void setMembers(List<TeamMember> members) { this.members = members; }
}
