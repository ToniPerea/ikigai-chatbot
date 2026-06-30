package com.ikigai.chatbot.dto;

public record ClientDto(
    String id,
    String name,
    String phone,
    String email,
    String preferences,
    String label
) {}
