package com.example.eureka_consumer.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.eureka_consumer.services.MessageConsumerService;

@RestController
@RequestMapping("/consumer")
public class MessageController {

    @Autowired
    private MessageConsumerService messageConsumerService;

    @GetMapping("/get-message")
    public String getMessage(@RequestHeader("Authorization") String authorizationHeader) {
        // Authorization llega como "Bearer <token>", hay que limpiar
        String token = authorizationHeader.replace("Bearer ", "");
        return messageConsumerService.consumeMessage(token);
    }
}
