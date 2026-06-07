package com.generated.ldesportsbar.model.tournament.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class CreateTournamentRequest {
  @NotBlank(message = "赛事名称不能为空")
  private String name;

  @NotBlank(message = "游戏类型不能为空")
  private String gameType;

  private String description;

  @NotNull(message = "门店ID不能为空")
  private Long storeId;

  @NotBlank(message = "门店名称不能为空")
  private String storeName;

  private String participationMode = "BOTH";

  @NotNull(message = "报名截止时间不能为空")
  private LocalDateTime registrationDeadline;

  @NotNull(message = "比赛开始时间不能为空")
  private LocalDateTime startTime;

  private LocalDateTime endTime;

  private Integer maxParticipants = 0;

  private Integer minTeamSize = 1;

  private Integer maxTeamSize = 5;

  private BigDecimal prizePool = BigDecimal.ZERO;

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public String getGameType() { return gameType; }
  public void setGameType(String gameType) { this.gameType = gameType; }
  public String getDescription() { return description; }
  public void setDescription(String description) { this.description = description; }
  public Long getStoreId() { return storeId; }
  public void setStoreId(Long storeId) { this.storeId = storeId; }
  public String getStoreName() { return storeName; }
  public void setStoreName(String storeName) { this.storeName = storeName; }
  public String getParticipationMode() { return participationMode; }
  public void setParticipationMode(String participationMode) { this.participationMode = participationMode; }
  public LocalDateTime getRegistrationDeadline() { return registrationDeadline; }
  public void setRegistrationDeadline(LocalDateTime registrationDeadline) { this.registrationDeadline = registrationDeadline; }
  public LocalDateTime getStartTime() { return startTime; }
  public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
  public LocalDateTime getEndTime() { return endTime; }
  public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
  public Integer getMaxParticipants() { return maxParticipants; }
  public void setMaxParticipants(Integer maxParticipants) { this.maxParticipants = maxParticipants; }
  public Integer getMinTeamSize() { return minTeamSize; }
  public void setMinTeamSize(Integer minTeamSize) { this.minTeamSize = minTeamSize; }
  public Integer getMaxTeamSize() { return maxTeamSize; }
  public void setMaxTeamSize(Integer maxTeamSize) { this.maxTeamSize = maxTeamSize; }
  public BigDecimal getPrizePool() { return prizePool; }
  public void setPrizePool(BigDecimal prizePool) { this.prizePool = prizePool; }
}
