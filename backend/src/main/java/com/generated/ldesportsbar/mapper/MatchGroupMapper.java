package com.generated.ldesportsbar.mapper;

import com.generated.ldesportsbar.model.tournament.MatchGroup;
import com.generated.ldesportsbar.model.tournament.MatchGroupMember;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Optional;

@Mapper
public interface MatchGroupMapper {
  @Insert("INSERT INTO match_groups (tournament_id, group_name) VALUES (#{tournamentId}, #{groupName})")
  @Options(useGeneratedKeys = true, keyProperty = "id")
  int insert(MatchGroup group);

  @Insert("INSERT INTO match_group_members (group_id, participant_type, participant_id, participant_name, seed) " +
          "VALUES (#{groupId}, #{participantType}, #{participantId}, #{participantName}, #{seed})")
  @Options(useGeneratedKeys = true, keyProperty = "id")
  int insertMember(MatchGroupMember member);

  @Select("SELECT * FROM match_groups WHERE id = #{id}")
  @Results({
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "groupName", column = "group_name"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "members", column = "id", many = @Many(select = "findMembersByGroupId"))
  })
  Optional<MatchGroup> findById(@Param("id") Long id);

  @Select("SELECT * FROM match_group_members WHERE group_id = #{groupId}")
  @Results({
    @Result(property = "groupId", column = "group_id"),
    @Result(property = "participantType", column = "participant_type"),
    @Result(property = "participantId", column = "participant_id"),
    @Result(property = "participantName", column = "participant_name")
  })
  List<MatchGroupMember> findMembersByGroupId(@Param("groupId") Long groupId);

  @Select("SELECT * FROM match_groups WHERE tournament_id = #{tournamentId} ORDER BY group_name")
  @Results({
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "groupName", column = "group_name"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "members", column = "id", many = @Many(select = "findMembersByGroupId"))
  })
  List<MatchGroup> findByTournamentId(@Param("tournamentId") Long tournamentId);

  @Delete("DELETE FROM match_groups WHERE tournament_id = #{tournamentId}")
  int deleteByTournamentId(@Param("tournamentId") Long tournamentId);
}
