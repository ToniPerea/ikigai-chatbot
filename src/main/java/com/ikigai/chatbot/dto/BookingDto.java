package com.ikigai.chatbot.dto;

public record BookingDto(
    String id,
    String clientName,
    String phone,
    String serviceName,
    String startsAt,
    String notes,
    String source
) {}
