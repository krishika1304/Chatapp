package com.example.chatapp.controller;

import com.example.chatapp.model.Chatmsg;
import com.example.chatapp.service.Chatservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Chatcontroller {

    @Autowired
    private Chatservice chatservice;

    @MessageMapping("/sendmsg")
    @SendTo("/topic/msg")
    public Chatmsg sendmsg(Chatmsg chatmsg) {

        return chatservice.save(chatmsg);

    }

    @GetMapping("/chat")
    public String chat(Model model) {

        model.addAttribute("messages", chatservice.getAllMessages());

        return "chat";
    }

}