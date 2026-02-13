package com.example.chatbot.controller;


import com.example.chatbot.repository.ChatRepository;
import com.example.chatbot.service.ChatService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.security.Principal;

@Controller
public class ChatController {

    private final ChatService chatService;
    private final ChatRepository chatRepository;

    public ChatController(ChatService chatService,
                          ChatRepository chatRepository) {
        this.chatService = chatService;
        this.chatRepository = chatRepository;
    }

    @GetMapping("/chat")
    public String chat(Model model, Principal principal) {

        if (principal == null) {
            return "redirect:/login";
        }

        model.addAttribute(
            "chats",
            chatRepository.findByUserEmail(principal.getName())
        );

        return "chat";
    }


    @PostMapping("/chat")
    public String send(@RequestParam String message, Principal principal) {

        if (principal == null) {
            return "redirect:/login";
        }

        chatService.processMessage(message, principal.getName());
        return "redirect:/chat";
    }


    @DeleteMapping("/chat/{id}")
    @ResponseBody
    public String delete(@PathVariable Long id) {

        if (!chatRepository.existsById(id)) {
            return "Chat not found";
        }

        chatRepository.deleteById(id);
        return "Deleted";
    }

}

