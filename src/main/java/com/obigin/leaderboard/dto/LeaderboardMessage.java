package com.obigin.leaderboard.dto;

import lombok.Data;

@Data
public class LeaderboardMessage {
    private String moitribePlayerId;
    private String leaderboardId;
    private Integer score;
}
