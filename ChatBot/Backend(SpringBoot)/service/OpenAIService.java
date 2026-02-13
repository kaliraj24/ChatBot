package com.example.chatbot.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;


@Service
public class OpenAIService {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.model:gpt-4o-mini}")
    private String model;

    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://api.openai.com/v1/chat/completions")
            .build();

    public String getAIReply(String userMessage) {
        try {
            Map<String, Object> body = Map.of(
                "model", model,
                "messages", List.of(
                    Map.of("role", "system", "content", "You are a helpful AI assistant."),
                    Map.of("role", "user", "content", userMessage)
                )
            );

            return webClient.post()
                    .header("Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .map(res -> {
                        List choices = (List) res.get("choices");
                        Map choice = (Map) choices.get(0);
                        Map message = (Map) choice.get("message");
                        return message.get("content").toString();
                    })
                    .block();

        } catch (Exception e) {
            e.printStackTrace();
            return "⚠️ AI service is temporarily unavailable.";
        }
    }

}

