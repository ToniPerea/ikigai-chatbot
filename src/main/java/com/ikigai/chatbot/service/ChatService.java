package com.ikigai.chatbot.service;

import com.ikigai.chatbot.model.ChatRequest;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String chat(ChatRequest request) {
        List<Message> history = request.getHistory().stream()
            .map(m -> "user".equals(m.getRole())
                ? (Message) new UserMessage(m.getContent())
                : new AssistantMessage(m.getContent()))
            .toList();

        return chatClient.prompt()
            .messages(history)
            .user(request.getMessage())
            .call()
            .content();
    }
}
