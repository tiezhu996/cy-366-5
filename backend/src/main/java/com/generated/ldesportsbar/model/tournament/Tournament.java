package com.generated.ldesportsbar.model.tournament;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Tournament {
  private Long id;
  private String name;
  private String gameType;
  private String description;
  private Long storeId;
  private String storeName;
  private ParticipationMode participationMode;
  private LocalDateTime registrationDeadline;
  private LocalDateTime startTime;
  private LocalDateTime endTime;
  private Integer maxParticipants;
  private Integer minTeamSize;
  private Integer maxTeamSize;
  private BigDecimal prizePool;
  private TournamentStatus status;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;

  public Tournament() {
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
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
  public ParticipationMode getParticipationMode() { return participationMode; }
  public void setParticipationMode(ParticipationMode participationMode) { this.participationMode = participationMode; }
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
  public TournamentStatus getStatus() { return status; }
  public void setStatus(TournamentStatus status) { this.status = status; }
  public LocalDateTime getCreatedAt() { return createdAt; }
  public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
  public LocalDateTime getUpdatedAt() { return updatedAt; }
  public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
