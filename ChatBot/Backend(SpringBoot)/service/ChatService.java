package com.example.chatbot.service;
import com.example.chatbot.model.ChatMessage;
import com.example.chatbot.model.User;
import com.example.chatbot.repository.ChatRepository;
import com.example.chatbot.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ChatService {

    private final OpenAIService openAIService;
    private final ChatRepository chatRepository;
    private final UserRepository userRepository;

    public ChatService(OpenAIService openAIService,
                       ChatRepository chatRepository,
                       UserRepository userRepository) {
        this.openAIService = openAIService;
        this.chatRepository = chatRepository;
        this.userRepository = userRepository;
    }

    public void processMessage(String message, String email) {

        // principal.getName() === email
    	User user = userRepository.findByEmail(email)
    	        .orElseThrow(() -> new RuntimeException("User not found"));


        String aiReply = openAIService.getAIReply(message);

        ChatMessage chat = new ChatMessage();
        chat.setUserMessage(message);
        chat.setBotReply(aiReply);
        chat.setTimestamp(LocalDateTime.now());
        chat.setUser(user);

        chatRepository.save(chat);
    }
}
