package com.obigin.leaderboard.dto;

import lombok.Data;

@Data
public class LeaderBoardResponse {
    public String moitribePlayerId;
    public String moitribePlayerName;
    public String leaderboardId;
    public String score;
    public String tag;
}
