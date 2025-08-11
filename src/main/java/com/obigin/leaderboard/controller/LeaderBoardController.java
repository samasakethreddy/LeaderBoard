package com.obigin.leaderboard.controller;

import com.obigin.leaderboard.service.LeaderBoardService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LeaderBoardController {

    LeaderBoardService leaderBoardService;

    public LeaderBoardController(LeaderBoardService leaderBoardService) {
        this.leaderBoardService = leaderBoardService;
    }
}