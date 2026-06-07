package com.generated.ldesportsbar.model.tournament;

public class MatchGroupMember {
  private Long id;
  private Long groupId;
  private String participantType;
  private Long participantId;
  private String participantName;
  private Integer seed;

  public MatchGroupMember() {
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public Long getGroupId() { return groupId; }
  public void setGroupId(Long groupId) { this.groupId = groupId; }
  public String getParticipantType() { return participantType; }
  public void setParticipantType(String participantType) { this.participantType = participantType; }
  public Long getParticipantId() { return participantId; }
  public void setParticipantId(Long participantId) { this.participantId = participantId; }
  public String getParticipantName() { return participantName; }
  public void setParticipantName(String participantName) { this.participantName = participantName; }
  public Integer getSeed() { return seed; }
  public void setSeed(Integer seed) { this.seed = seed; }
}
