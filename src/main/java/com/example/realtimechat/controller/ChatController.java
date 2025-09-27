package com.example.realtimechat.controller;

import com.example.realtimechat.dto.ChatMessage;
import com.example.realtimechat.model.User;
import com.example.realtimechat.service.ChatService;
import com.example.realtimechat.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "*")
public class ChatController {
    
    @Autowired
    private ChatService chatService;
    
    @Autowired
    private UserService userService;
    
    @MessageMapping("/send")
    @SendTo("/topic/messages")
    public ChatMessage sendMessage(@Payload ChatMessage chatMessage, SimpMessageHeaderAccessor headerAccessor) {
        Authentication auth = (Authentication) headerAccessor.getUser();
        if (auth != null) {
            chatMessage.setSender(auth.getName());
        }
        chatService.sendMessage(chatMessage);
        return chatMessage;
    }
    
    @MessageMapping("/send.private")
    public void sendPrivateMessage(@Payload ChatMessage chatMessage, SimpMessageHeaderAccessor headerAccessor) {
        Authentication auth = (Authentication) headerAccessor.getUser();
        if (auth != null) {
            chatMessage.setSender(auth.getName());
        }
        chatService.sendMessage(chatMessage);
    }
    
    @MessageMapping("/send.group")
    public void sendGroupMessage(@Payload ChatMessage chatMessage, SimpMessageHeaderAccessor headerAccessor) {
        Authentication auth = (Authentication) headerAccessor.getUser();
        if (auth != null) {
            chatMessage.setSender(auth.getName());
        }
        chatService.sendMessage(chatMessage);
    }
    
    @GetMapping("/conversation/{username1}/{username2}")
    public ResponseEntity<List<ChatMessage>> getConversation(@PathVariable String username1, @PathVariable String username2) {
        List<ChatMessage> messages = chatService.getConversation(username1, username2);
        return ResponseEntity.ok(messages);
    }
    
    @GetMapping("/group/{groupId}")
    public ResponseEntity<List<ChatMessage>> getGroupMessages(@PathVariable String groupId) {
        List<ChatMessage> messages = chatService.getGroupMessages(groupId);
        return ResponseEntity.ok(messages);
    }
    
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    
    @GetMapping("/users/online")
    public ResponseEntity<List<User>> getOnlineUsers() {
        List<User> users = userService.getOnlineUsers();
        return ResponseEntity.ok(users);
    }
}
