package com.example.chatapp.service;

import com.example.chatapp.model.Chatmsg;
import com.example.chatapp.repository.ChatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class Chatservice {

    @Autowired
    private ChatRepository chatRepository;

    public Chatmsg save(Chatmsg chatmsg) {

        chatmsg.setTimestamp(LocalDateTime.now());

        return chatRepository.save(chatmsg);

    }

    public List<Chatmsg> getAllMessages() {

        return chatRepository.findAllByOrderByTimestampAsc();

    }

}