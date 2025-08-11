package com.obigin.leaderboard.repository;

import com.obigin.leaderboard.model.LeaderBoard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaderBoardRepo extends JpaRepository<LeaderBoard, String> {

    // Fetch leaderboard entries in descending order of score
    List<LeaderBoard> findAllByLeaderboardIdOrderByScoreDesc(String leaderboardId);

    // Fetch leaderboard entries in ascending order of score
    List<LeaderBoard> findAllByLeaderboardIdOrderByScoreAsc(String leaderboardId);

    // Find a player's entry in a specific leaderboard
    Optional<LeaderBoard> findByMoitribePlayerIdAndLeaderboardId(String moitribePlayerId, String leaderboardId);
}
