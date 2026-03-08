package com.chat_app.chat_app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ChatControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Test
    void testCreateChatRoom() throws Exception {

        mockMvc.perform(post("/api/chatapp/chatrooms")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"roomName\":\"general\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void testJoinRoom() throws Exception {

        mockMvc.perform(post("/api/chatapp/chatrooms/general/join")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"participant\":\"guest_user\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void testSendMessage() throws Exception {

        mockMvc.perform(post("/api/chatapp/chatrooms/general/messages")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"participant\":\"guest_user\",\"message\":\"Hello\"}"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetMessages() throws Exception {

        mockMvc.perform(get("/api/chatapp/chatrooms/general/messages")
                        .param("limit", "10"))
                .andExpect(status().isOk());
    }
}
