package com.example.chatbot.repository;

import com.example.chatbot.model.ChatMessage;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ChatRepository extends JpaRepository<ChatMessage, Long> {
	List<ChatMessage> findByUserEmail(String email);

}

