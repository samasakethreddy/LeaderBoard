package com.obigin.leaderboard.dto;

import lombok.Data;

@Data
public class LeaderBoardMetaResponse {
    public String leaderboardId;
    public String gameId;
    public String name;
    public String description;
    public String iconURL;
    public String sort;
    public Integer maxValue;
    public Integer minValue;
    public Boolean enabled;
}
