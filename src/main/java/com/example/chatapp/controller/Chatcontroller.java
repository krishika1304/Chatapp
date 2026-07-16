package com.example.chatapp.controller;

import com.example.chatapp.model.Chatmsg;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Chatcontroller {

    @MessageMapping("/sendmsg")
    @SendTo("/topic/msg")
    public Chatmsg sendmsg(Chatmsg chatmsg) {
        return chatmsg;
    }

    @GetMapping("/chat")
    public String chat() {
        return "chat";
    }
}