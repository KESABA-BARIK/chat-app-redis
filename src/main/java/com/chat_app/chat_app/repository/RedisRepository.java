package com.chat_app.chat_app.repository;


import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class RedisRepository {
    private final RedisTemplate<String, Object> redisTemplate;

    public void createRoom(String roomId) {
        redisTemplate.opsForHash().put("chat:rooms", roomId, roomId);
    }

    public boolean roomExists(String roomId) {
        return redisTemplate.opsForHash().hasKey("chat:rooms", roomId);
    }

    public void addParticipant(String roomId, String participant) {
        redisTemplate.opsForSet().add("chat:room:" + roomId + ":users", participant);
    }

    public void saveMessage(String roomId, String message) {
        redisTemplate.opsForList().leftPush("chat:room:" + roomId + ":messages", message);
    }

    public List<Object> getMessages(String roomId, int limit) {
        return redisTemplate.opsForList()
                .range("chat:room:" + roomId + ":messages", 0, limit - 1);
    }
}
