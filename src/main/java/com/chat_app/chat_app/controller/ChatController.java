package com.chat_app.chat_app.controller;


import com.chat_app.chat_app.dto.*;
import com.chat_app.chat_app.service.ChatService;
import com.chat_app.chat_app.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/chatapp/chatrooms")
@RequiredArgsConstructor
public class ChatController {
    private final ChatService chatService;

    @PostMapping
    public ApiResponse createRoom(@RequestBody CreateRoomRequest request) {
        return chatService.createRoom(request.getRoomName());
    }

    @PostMapping("/{roomId}/join")
    public ApiResponse joinRoom(
            @PathVariable String roomId,
            @RequestBody JoinRoomRequest request) {

        return chatService.joinRoom(roomId, request.getParticipant());
    }

    @PostMapping("/{roomId}/messages")
    public ApiResponse sendMessage(
            @PathVariable String roomId,
            @RequestBody SendMessageRequest request) throws Exception {

        return chatService.sendMessage(roomId, request);
    }

    @GetMapping("/{roomId}/messages")
    public ApiResponse getMessages(
            @PathVariable String roomId,
            @RequestParam(defaultValue = "10") int limit) throws Exception {

        return chatService.getMessages(roomId, limit);
    }
}
