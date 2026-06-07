package com.generated.ldesportsbar.model.tournament.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class TeamRegistrationRequest {
  @NotNull(message = "赛事ID不能为空")
  private Long tournamentId;

  @NotBlank(message = "战队名称不能为空")
  private String teamName;

  @NotNull(message = "队长ID不能为空")
  private Long captainId;

  @NotBlank(message = "队长名称不能为空")
  private String captainName;

  @NotNull(message = "队员列表不能为空")
  private List<TeamMemberRequest> members;

  public Long getTournamentId() { return tournamentId; }
  public void setTournamentId(Long tournamentId) { this.tournamentId = tournamentId; }
  public String getTeamName() { return teamName; }
  public void setTeamName(String teamName) { this.teamName = teamName; }
  public Long getCaptainId() { return captainId; }
  public void setCaptainId(Long captainId) { this.captainId = captainId; }
  public String getCaptainName() { return captainName; }
  public void setCaptainName(String captainName) { this.captainName = captainName; }
  public List<TeamMemberRequest> getMembers() { return members; }
  public void setMembers(List<TeamMemberRequest> members) { this.members = members; }
}
