package com.generated.ldesportsbar.mapper;

import com.generated.ldesportsbar.model.tournament.Team;
import com.generated.ldesportsbar.model.tournament.TeamMember;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Optional;

@Mapper
public interface TeamMapper {
  @Insert("INSERT INTO teams (name, logo_url, captain_id, tournament_id) " +
          "VALUES (#{name}, #{logoUrl}, #{captainId}, #{tournamentId})")
  @Options(useGeneratedKeys = true, keyProperty = "id")
  int insert(Team team);

  @Select("SELECT * FROM teams WHERE id = #{id}")
  @Results({
    @Result(property = "logoUrl", column = "logo_url"),
    @Result(property = "captainId", column = "captain_id"),
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "members", column = "id", many = @Many(select = "findMembersByTeamId"))
  })
  Optional<Team> findById(@Param("id") Long id);

  @Select("SELECT * FROM team_members WHERE team_id = #{teamId}")
  @Results({
    @Result(property = "teamId", column = "team_id"),
    @Result(property = "playerId", column = "player_id"),
    @Result(property = "playerName", column = "player_name"),
    @Result(property = "isCaptain", column = "is_captain"),
    @Result(property = "joinedAt", column = "joined_at")
  })
  List<TeamMember> findMembersByTeamId(@Param("teamId") Long teamId);

  @Insert("INSERT INTO team_members (team_id, player_id, player_name, is_captain) " +
          "VALUES (#{teamId}, #{playerId}, #{playerName}, #{isCaptain})")
  @Options(useGeneratedKeys = true, keyProperty = "id")
  int insertMember(TeamMember member);

  @Select("SELECT * FROM teams WHERE tournament_id = #{tournamentId}")
  @Results({
    @Result(property = "logoUrl", column = "logo_url"),
    @Result(property = "captainId", column = "captain_id"),
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "members", column = "id", many = @Many(select = "findMembersByTeamId"))
  })
  List<Team> findByTournamentId(@Param("tournamentId") Long tournamentId);

  @Select("SELECT COUNT(*) FROM teams WHERE tournament_id = #{tournamentId}")
  long countByTournamentId(@Param("tournamentId") Long tournamentId);

  @Select("SELECT COUNT(*) FROM teams")
  long countAll();
}
