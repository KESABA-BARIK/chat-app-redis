package com.chat_app.chat_app.service;

import com.chat_app.chat_app.dto.SendMessageRequest;
import com.chat_app.chat_app.model.ChatMessage;
import com.chat_app.chat_app.util.ApiResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import com.chat_app.chat_app.repository.RedisRepository;

@Service
@RequiredArgsConstructor
public class ChatService {
    private final RedisRepository redisRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final StringRedisTemplate stringRedisTemplate;

    public ApiResponse createRoom(String roomName) {

        if (redisRepository.roomExists(roomName)) {
            throw new RuntimeException("Room already exists");
        }

        redisRepository.createRoom(roomName);

        return new ApiResponse(
                "Chat room " + roomName + " created successfully",
                "success",
                roomName
        );
    }

    public ApiResponse joinRoom(String roomId, String participant) {

        if (!redisRepository.roomExists(roomId)) {
            throw new RuntimeException("Room does not exist");
        }

        redisRepository.addParticipant(roomId, participant);

        return new ApiResponse(
                "User " + participant + " joined chat room " + roomId,
                "success",
                null
        );
    }

    public ApiResponse sendMessage(String roomId, SendMessageRequest request)
            throws JsonProcessingException {

        if (!redisRepository.roomExists(roomId)) {
            throw new RuntimeException("Room does not exist");
        }

        ChatMessage message = new ChatMessage(
                request.getParticipant(),
                request.getMessage(),
                Instant.now().toString()
        );

        String json = objectMapper.writeValueAsString(message);

        redisRepository.saveMessage(roomId, json);

        stringRedisTemplate.convertAndSend(
                "chatroom:" + roomId,
                json
        );

        return new ApiResponse(
                "Message sent successfully",
                "success",
                null
        );
    }

    public ApiResponse getMessages(String roomId, int limit) throws Exception{

        if (!redisRepository.roomExists(roomId)) {
            throw new RuntimeException("Room does not exist");
        }

        List<Object> messages = redisRepository.getMessages(roomId, limit);

        List<ChatMessage> parsedMessages = new ArrayList<>();

        for (Object msg : messages) {

            ChatMessage message = objectMapper.readValue(
                    msg.toString(),
                    ChatMessage.class
            );

            parsedMessages.add(message);
        }

        return new ApiResponse(
                "Messages retrieved",
                "success",
                parsedMessages
        );
    }
}
