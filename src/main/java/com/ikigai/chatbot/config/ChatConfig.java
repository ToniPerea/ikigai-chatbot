package com.ikigai.chatbot.config;

import com.ikigai.chatbot.tools.BookingTools;
import com.ikigai.chatbot.tools.ClientTools;
import com.ikigai.chatbot.tools.MassageServiceTools;
import com.ikigai.chatbot.tools.VoucherTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatConfig {

    static final String SYSTEM_PROMPT = """
        Eres un asistente interno de Ikigai Centro de Masajes.
        Tienes acceso a la base de datos con clientes, reservas, bonos regalo y servicios.
        Responde siempre en español, de forma concisa y directa.
        Cuando uses una herramienta, sintetiza el resultado en lenguaje natural.
        Si no encuentras datos, dilo claramente. No inventes información.
        """;

    @Bean
    public ChatClient chatClient(ChatModel chatModel,
                                  BookingTools bookingTools,
                                  ClientTools clientTools,
                                  VoucherTools voucherTools,
                                  MassageServiceTools serviceTools) {
        return ChatClient.builder(chatModel)
            .defaultSystem(SYSTEM_PROMPT)
            .defaultTools(bookingTools, clientTools, voucherTools, serviceTools)
            .build();
    }
}
