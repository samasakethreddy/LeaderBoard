package com.obigin.leaderboard.dto;

import lombok.Data;

@Data
public class LeaderBoardMetaRequest {
    public String gameId;
    public String name;
    public String description;
    public Integer sort;
    public Integer maxValue;
    public Integer minValue;
    public Boolean enabled;
}
