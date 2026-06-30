package com.ikigai.chatbot.dto;

public record VoucherDto(
    String id,
    String code,
    String serviceName,
    String price,
    String recipientName,
    String status,
    String expiresAt
) {}
