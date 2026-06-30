package com.ikigai.chatbot.dto;

public record MassageServiceDto(
    String id,
    String name,
    String description,
    Integer duration,
    String price,
    boolean active
) {}
