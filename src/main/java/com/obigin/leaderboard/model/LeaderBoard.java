package com.obigin.leaderboard.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LeaderBoard {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    public String Id;
    public String moitribePlayerId;
    public String leaderboardId;
    public Integer score;
    public String tag;
}
