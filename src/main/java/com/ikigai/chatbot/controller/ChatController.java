package com.ikigai.chatbot.controller;

import com.ikigai.chatbot.model.ChatRequest;
import com.ikigai.chatbot.model.ChatResponse;
import com.ikigai.chatbot.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest request) {
        return new ChatResponse(chatService.chat(request));
    }
}
