package com.example.chatapp.repository;

import com.example.chatapp.model.Chatmsg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatRepository extends JpaRepository<Chatmsg, Long> {

    List<Chatmsg> findAllByOrderByTimestampAsc();

}