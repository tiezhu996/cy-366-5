package com.generated.ldesportsbar.mapper;

import com.generated.ldesportsbar.model.tournament.Registration;
import com.generated.ldesportsbar.model.tournament.RegistrationStatus;
import com.generated.ldesportsbar.model.tournament.RegistrationType;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Optional;

@Mapper
public interface RegistrationMapper {
  @Insert("INSERT INTO registrations (tournament_id, registration_type, player_id, player_name, team_id, status) " +
          "VALUES (#{tournamentId}, #{registrationType}, #{playerId}, #{playerName}, #{teamId}, #{status})")
  @Options(useGeneratedKeys = true, keyProperty = "id")
  int insert(Registration registration);

  @Update("UPDATE registrations SET status = #{status} WHERE id = #{id}")
  int updateStatus(@Param("id") Long id, @Param("status") RegistrationStatus status);

  @Select("SELECT * FROM registrations WHERE id = #{id}")
  @Results({
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "registrationType", column = "registration_type"),
    @Result(property = "playerId", column = "player_id"),
    @Result(property = "playerName", column = "player_name"),
    @Result(property = "teamId", column = "team_id"),
    @Result(property = "registeredAt", column = "registered_at")
  })
  Optional<Registration> findById(@Param("id") Long id);

  @Select("SELECT * FROM registrations WHERE tournament_id = #{tournamentId} ORDER BY registered_at DESC")
  @Results({
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "registrationType", column = "registration_type"),
    @Result(property = "playerId", column = "player_id"),
    @Result(property = "playerName", column = "player_name"),
    @Result(property = "teamId", column = "team_id"),
    @Result(property = "registeredAt", column = "registered_at")
  })
  List<Registration> findByTournamentId(@Param("tournamentId") Long tournamentId);

  @Select("SELECT * FROM registrations WHERE tournament_id = #{tournamentId} AND registration_type = #{type} ORDER BY registered_at DESC")
  @Results({
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "registrationType", column = "registration_type"),
    @Result(property = "playerId", column = "player_id"),
    @Result(property = "playerName", column = "player_name"),
    @Result(property = "teamId", column = "team_id"),
    @Result(property = "registeredAt", column = "registered_at")
  })
  List<Registration> findByTournamentIdAndType(@Param("tournamentId") Long tournamentId, @Param("type") RegistrationType type);

  @Select("SELECT * FROM registrations WHERE player_id = #{playerId} ORDER BY registered_at DESC")
  @Results({
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "registrationType", column = "registration_type"),
    @Result(property = "playerId", column = "player_id"),
    @Result(property = "playerName", column = "player_name"),
    @Result(property = "teamId", column = "team_id"),
    @Result(property = "registeredAt", column = "registered_at")
  })
  List<Registration> findByPlayerId(@Param("playerId") Long playerId);

  @Select("SELECT * FROM registrations WHERE tournament_id = #{tournamentId} AND player_id = #{playerId}")
  @Results({
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "registrationType", column = "registration_type"),
    @Result(property = "playerId", column = "player_id"),
    @Result(property = "playerName", column = "player_name"),
    @Result(property = "teamId", column = "team_id"),
    @Result(property = "registeredAt", column = "registered_at")
  })
  Optional<Registration> findByTournamentAndPlayer(@Param("tournamentId") Long tournamentId, @Param("playerId") Long playerId);

  @Select("SELECT COUNT(*) FROM registrations WHERE tournament_id = #{tournamentId}")
  long countByTournamentId(@Param("tournamentId") Long tournamentId);

  @Select("SELECT COUNT(*) FROM registrations")
  long countAll();
}
