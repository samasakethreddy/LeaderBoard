package com.obigin.leaderboard.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaderBoardMeta {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    public String leaderboardId;
    public String gameId;
    public String name;
    public String description;
    public String iconURL;
    public Integer sort; // 0-asc, 1-desc
    public Integer maxValue;
    public Integer minValue;
    public Boolean enabled;

}
