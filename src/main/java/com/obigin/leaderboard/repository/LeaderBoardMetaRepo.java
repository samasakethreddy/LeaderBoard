package com.obigin.leaderboard.repository;

import com.obigin.leaderboard.model.LeaderBoardMeta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaderBoardMetaRepo extends JpaRepository<LeaderBoardMeta, String> {
}
