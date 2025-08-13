package com.obigin.leaderboard.controller;

import com.obigin.leaderboard.rabbitMQ.MessageProducer;
import com.obigin.leaderboard.service.LeaderBoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class LeaderBoardController {

    LeaderBoardService leaderBoardService;
    private MessageProducer producer;


    public LeaderBoardController(LeaderBoardService leaderBoardService, MessageProducer producer) {
        this.leaderBoardService = leaderBoardService;
        this.producer = producer;
    }

    @GetMapping("/send")
    public String sendMessage(@RequestParam String message) {
        producer.sendMessage(message);
        System.out.println("Sent message: " + message);
        return "Message sent to RabbitMQ: " + message;
    }

//    Few more controllers to create Leaderboard, get LeaderBoard, submit score
//    Submit score can happen directly or indirectly via RabbitMQ to handle heavy traffic

}