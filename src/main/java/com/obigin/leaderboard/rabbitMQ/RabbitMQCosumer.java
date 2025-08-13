package com.obigin.leaderboard.rabbitMQ;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.obigin.leaderboard.dto.LeaderboardMessage;
import com.obigin.leaderboard.service.LeaderBoardService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class RabbitMQCosumer {

    private final LeaderBoardService leaderBoardService;
    private final ObjectMapper mapper;

    public RabbitMQCosumer(LeaderBoardService leaderBoardService, ObjectMapper mapper) {
        this.leaderBoardService = leaderBoardService;
        this.mapper = mapper;
    }

    @RabbitListener(queues = "leaderboard")
    public void Listen(String message) {

        LeaderboardMessage msg = mapper.convertValue(message, LeaderboardMessage.class);

        leaderBoardService.submitScore(msg.getMoitribePlayerId(), msg.getLeaderboardId(), msg.getScore());
        System.out.println("RabbitMQ Consumer Listen Message: " + message);
    }
}
