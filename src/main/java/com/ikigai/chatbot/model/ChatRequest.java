package com.ikigai.chatbot.model;

import java.util.List;

public class ChatRequest {
    private String message;
    private List<ChatMessage> history;

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public List<ChatMessage> getHistory() { return history != null ? history : List.of(); }
    public void setHistory(List<ChatMessage> history) { this.history = history; }
}
