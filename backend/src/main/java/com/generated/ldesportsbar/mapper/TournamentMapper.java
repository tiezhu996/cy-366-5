package com.generated.ldesportsbar.mapper;

import com.generated.ldesportsbar.model.tournament.Tournament;
import com.generated.ldesportsbar.model.tournament.TournamentStatus;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Optional;

@Mapper
public interface TournamentMapper {
  @Insert("INSERT INTO tournaments (name, game_type, description, store_id, store_name, participation_mode, registration_deadline, start_time, end_time, max_participants, min_team_size, max_team_size, prize_pool, status) " +
          "VALUES (#{name}, #{gameType}, #{description}, #{storeId}, #{storeName}, #{participationMode}, #{registrationDeadline}, #{startTime}, #{endTime}, #{maxParticipants}, #{minTeamSize}, #{maxTeamSize}, #{prizePool}, #{status})")
  @Options(useGeneratedKeys = true, keyProperty = "id")
  int insert(Tournament tournament);

  @Update("UPDATE tournaments SET name = #{name}, game_type = #{gameType}, description = #{description}, " +
          "participation_mode = #{participationMode}, registration_deadline = #{registrationDeadline}, " +
          "start_time = #{startTime}, end_time = #{endTime}, max_participants = #{maxParticipants}, " +
          "min_team_size = #{minTeamSize}, max_team_size = #{maxTeamSize}, prize_pool = #{prizePool}, " +
          "status = #{status} WHERE id = #{id}")
  int update(Tournament tournament);

  @Update("UPDATE tournaments SET status = #{status} WHERE id = #{id}")
  int updateStatus(@Param("id") Long id, @Param("status") TournamentStatus status);

  @Select("SELECT * FROM tournaments WHERE id = #{id}")
  @Results({
    @Result(property = "gameType", column = "game_type"),
    @Result(property = "storeId", column = "store_id"),
    @Result(property = "storeName", column = "store_name"),
    @Result(property = "participationMode", column = "participation_mode"),
    @Result(property = "registrationDeadline", column = "registration_deadline"),
    @Result(property = "startTime", column = "start_time"),
    @Result(property = "endTime", column = "end_time"),
    @Result(property = "maxParticipants", column = "max_participants"),
    @Result(property = "minTeamSize", column = "min_team_size"),
    @Result(property = "maxTeamSize", column = "max_team_size"),
    @Result(property = "prizePool", column = "prize_pool"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "updatedAt", column = "updated_at")
  })
  Optional<Tournament> findById(@Param("id") Long id);

  @Select("SELECT * FROM tournaments ORDER BY created_at DESC")
  @Results({
    @Result(property = "gameType", column = "game_type"),
    @Result(property = "storeId", column = "store_id"),
    @Result(property = "storeName", column = "store_name"),
    @Result(property = "participationMode", column = "participation_mode"),
    @Result(property = "registrationDeadline", column = "registration_deadline"),
    @Result(property = "startTime", column = "start_time"),
    @Result(property = "endTime", column = "end_time"),
    @Result(property = "maxParticipants", column = "max_participants"),
    @Result(property = "minTeamSize", column = "min_team_size"),
    @Result(property = "maxTeamSize", column = "max_team_size"),
    @Result(property = "prizePool", column = "prize_pool"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "updatedAt", column = "updated_at")
  })
  List<Tournament> findAll();

  @Select("SELECT * FROM tournaments WHERE store_id = #{storeId} ORDER BY created_at DESC")
  @Results({
    @Result(property = "gameType", column = "game_type"),
    @Result(property = "storeId", column = "store_id"),
    @Result(property = "storeName", column = "store_name"),
    @Result(property = "participationMode", column = "participation_mode"),
    @Result(property = "registrationDeadline", column = "registration_deadline"),
    @Result(property = "startTime", column = "start_time"),
    @Result(property = "endTime", column = "end_time"),
    @Result(property = "maxParticipants", column = "max_participants"),
    @Result(property = "minTeamSize", column = "min_team_size"),
    @Result(property = "maxTeamSize", column = "max_team_size"),
    @Result(property = "prizePool", column = "prize_pool"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "updatedAt", column = "updated_at")
  })
  List<Tournament> findByStoreId(@Param("storeId") Long storeId);

  @Select("SELECT * FROM tournaments WHERE status = #{status} ORDER BY created_at DESC")
  @Results({
    @Result(property = "gameType", column = "game_type"),
    @Result(property = "storeId", column = "store_id"),
    @Result(property = "storeName", column = "store_name"),
    @Result(property = "participationMode", column = "participation_mode"),
    @Result(property = "registrationDeadline", column = "registration_deadline"),
    @Result(property = "startTime", column = "start_time"),
    @Result(property = "endTime", column = "end_time"),
    @Result(property = "maxParticipants", column = "max_participants"),
    @Result(property = "minTeamSize", column = "min_team_size"),
    @Result(property = "maxTeamSize", column = "max_team_size"),
    @Result(property = "prizePool", column = "prize_pool"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "updatedAt", column = "updated_at")
  })
  List<Tournament> findByStatus(@Param("status") TournamentStatus status);

  @Select("SELECT COUNT(*) FROM tournaments WHERE status = #{status}")
  long countByStatus(@Param("status") TournamentStatus status);

  @Select("SELECT COUNT(*) FROM tournaments")
  long countAll();
}
