package com.generated.ldesportsbar.model.tournament;

import java.time.LocalDateTime;
import java.util.List;

public class MatchGroup {
  private Long id;
  private Long tournamentId;
  private String groupName;
  private LocalDateTime createdAt;
  private List<MatchGroupMember> members;

  public MatchGroup() {
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getTournamentId() { return tournamentId; }
  public void setTournamentId(Long tournamentId) { this.tournamentId = tournamentId; }
  public String getGroupName() { return groupName; }
  public void setGroupName(String groupName) { this.groupName = groupName; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public List<MatchGroupMember> getMembers() { return members; }
  public void setMembers(List<MatchGroupMember> members) { this.members = members; }
}
