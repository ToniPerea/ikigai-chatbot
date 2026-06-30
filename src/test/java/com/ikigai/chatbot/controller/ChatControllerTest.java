package com.ikigai.chatbot.controller;

import com.ikigai.chatbot.model.ChatRequest;
import com.ikigai.chatbot.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ChatController.class)
class ChatControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ChatService chatService;

    @Test
    void postChat_returnsAnswerJson() throws Exception {
        when(chatService.chat(any(ChatRequest.class))).thenReturn("Hoy hay 2 reservas.");

        mockMvc.perform(post("/api/chat")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"message": "¿cuántas reservas hay hoy?", "history": []}
                    """))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON))
            .andExpect(jsonPath("$.answer").value("Hoy hay 2 reservas."));
    }

    @Test
    void postChat_withNullHistory_doesNotCrash() throws Exception {
        when(chatService.chat(any(ChatRequest.class))).thenReturn("OK.");

        mockMvc.perform(post("/api/chat")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"message": "test"}
                    """))
            .andExpect(status().isOk());
    }
}
