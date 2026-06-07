package com.generated.ldesportsbar.mapper;

import com.generated.ldesportsbar.model.tournament.Match;
import com.generated.ldesportsbar.model.tournament.MatchResult;
import com.generated.ldesportsbar.model.tournament.MatchStatus;
import org.apache.ibatis.annotations.*;
import java.util.List;
import java.util.Optional;

@Mapper
public interface MatchMapper {
  @Insert("INSERT INTO matches (tournament_id, group_id, match_round, participant1_type, participant1_id, participant1_name, " +
          "participant2_type, participant2_id, participant2_name, match_time, status, best_of) " +
          "VALUES (#{tournamentId}, #{groupId}, #{matchRound}, #{participant1Type}, #{participant1Id}, #{participant1Name}, " +
          "#{participant2Type}, #{participant2Id}, #{participant2Name}, #{matchTime}, #{status}, #{bestOf})")
  @Options(useGeneratedKeys = true, keyProperty = "id")
  int insert(Match match);

  @Update("UPDATE matches SET status = #{status} WHERE id = #{id}")
  int updateStatus(@Param("id") Long id, @Param("status") MatchStatus status);

  @Select("SELECT * FROM matches WHERE id = #{id}")
  @Results({
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "groupId", column = "group_id"),
    @Result(property = "matchRound", column = "match_round"),
    @Result(property = "participant1Type", column = "participant1_type"),
    @Result(property = "participant1Id", column = "participant1_id"),
    @Result(property = "participant1Name", column = "participant1_name"),
    @Result(property = "participant2Type", column = "participant2_type"),
    @Result(property = "participant2Id", column = "participant2_id"),
    @Result(property = "participant2Name", column = "participant2_name"),
    @Result(property = "matchTime", column = "match_time"),
    @Result(property = "bestOf", column = "best_of"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "result", column = "id", one = @One(select = "findResultByMatchId"))
  })
  Optional<Match> findById(@Param("id") Long id);

  @Select("SELECT * FROM match_results WHERE match_id = #{matchId}")
  @Results({
    @Result(property = "matchId", column = "match_id"),
    @Result(property = "winnerType", column = "winner_type"),
    @Result(property = "winnerId", column = "winner_id"),
    @Result(property = "winnerName", column = "winner_name"),
    @Result(property = "loserType", column = "loser_type"),
    @Result(property = "loserId", column = "loser_id"),
    @Result(property = "loserName", column = "loser_name"),
    @Result(property = "scoreWinner", column = "score_winner"),
    @Result(property = "scoreLoser", column = "score_loser"),
    @Result(property = "matchDetails", column = "match_details"),
    @Result(property = "completedAt", column = "completed_at")
  })
  MatchResult findResultByMatchId(@Param("matchId") Long matchId);

  @Insert("INSERT INTO match_results (match_id, winner_type, winner_id, winner_name, loser_type, loser_id, loser_name, " +
          "score_winner, score_loser, match_details) " +
          "VALUES (#{matchId}, #{winnerType}, #{winnerId}, #{winnerName}, #{loserType}, #{loserId}, #{loserName}, " +
          "#{scoreWinner}, #{scoreLoser}, #{matchDetails})")
  @Options(useGeneratedKeys = true, keyProperty = "id")
  int insertResult(MatchResult result);

  @Select("SELECT * FROM matches WHERE tournament_id = #{tournamentId} ORDER BY match_time")
  @Results({
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "groupId", column = "group_id"),
    @Result(property = "matchRound", column = "match_round"),
    @Result(property = "participant1Type", column = "participant1_type"),
    @Result(property = "participant1Id", column = "participant1_id"),
    @Result(property = "participant1Name", column = "participant1_name"),
    @Result(property = "participant2Type", column = "participant2_type"),
    @Result(property = "participant2Id", column = "participant2_id"),
    @Result(property = "participant2Name", column = "participant2_name"),
    @Result(property = "matchTime", column = "match_time"),
    @Result(property = "bestOf", column = "best_of"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "result", column = "id", one = @One(select = "findResultByMatchId"))
  })
  List<Match> findByTournamentId(@Param("tournamentId") Long tournamentId);

  @Select("SELECT * FROM matches WHERE tournament_id = #{tournamentId} AND status = #{status} ORDER BY match_time")
  @Results({
    @Result(property = "tournamentId", column = "tournament_id"),
    @Result(property = "groupId", column = "group_id"),
    @Result(property = "matchRound", column = "match_round"),
    @Result(property = "participant1Type", column = "participant1_type"),
    @Result(property = "participant1Id", column = "participant1_id"),
    @Result(property = "participant1Name", column = "participant1_name"),
    @Result(property = "participant2Type", column = "participant2_type"),
    @Result(property = "participant2Id", column = "participant2_id"),
    @Result(property = "participant2Name", column = "participant2_name"),
    @Result(property = "matchTime", column = "match_time"),
    @Result(property = "bestOf", column = "best_of"),
    @Result(property = "createdAt", column = "created_at"),
    @Result(property = "result", column = "id", one = @One(select = "findResultByMatchId"))
  })
  List<Match> findByTournamentIdAndStatus(@Param("tournamentId") Long tournamentId, @Param("status") MatchStatus status);

  @Select("SELECT COUNT(*) FROM matches")
  long countAll();

  @Select("SELECT COUNT(*) FROM matches WHERE tournament_id = #{tournamentId}")
  long countByTournamentId(@Param("tournamentId") Long tournamentId);
}
