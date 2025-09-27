package com.example.realtimechat.service;

import com.example.realtimechat.dto.ChatMessage;
import com.example.realtimechat.model.Message;
import com.example.realtimechat.model.User;
import com.example.realtimechat.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ChatService {
    
    @Autowired
    private MessageRepository messageRepository;
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private SimpMessagingTemplate messagingTemplate;
    
    public void sendMessage(ChatMessage chatMessage) {
        User sender = userService.findByUsername(chatMessage.getSender());
        Message message;
        
        if (chatMessage.getGroupId() != null) {
            // Group message
            message = new Message(chatMessage.getContent(), sender, chatMessage.getGroupId());
        } else {
            // Direct message
            User receiver = userService.findByUsername(chatMessage.getReceiver());
            message = new Message(chatMessage.getContent(), sender, receiver);
        }
        
        message = messageRepository.save(message);
        
        // Convert to DTO and send via WebSocket
        ChatMessage responseMessage = convertToDto(message);
        
        if (chatMessage.getGroupId() != null) {
            // Send to group
            messagingTemplate.convertAndSend("/topic/group/" + chatMessage.getGroupId(), responseMessage);
        } else {
            // Send to specific user
            messagingTemplate.convertAndSendToUser(chatMessage.getReceiver(), "/queue/messages", responseMessage);
        }
    }
    
    public List<ChatMessage> getConversation(String username1, String username2) {
        User user1 = userService.findByUsername(username1);
        User user2 = userService.findByUsername(username2);
        
        List<Message> messages = messageRepository.findConversationBetweenUsers(user1, user2);
        return messages.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    public List<ChatMessage> getGroupMessages(String groupId) {
        List<Message> messages = messageRepository.findByGroupId(groupId);
        return messages.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
    
    private ChatMessage convertToDto(Message message) {
        ChatMessage dto = new ChatMessage();
        dto.setContent(message.getContent());
        dto.setSender(message.getSender().getUsername());
        dto.setMessageType(message.getMessageType());
        
        // Show "just now" for recent messages, otherwise show relative time
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime messageTime = message.getCreatedAt();
        long minutesDiff = java.time.Duration.between(messageTime, now).toMinutes();
        
        if (minutesDiff < 1) {
            dto.setTimestamp("just now");
        } else if (minutesDiff < 60) {
            dto.setTimestamp(minutesDiff + "m ago");
        } else if (minutesDiff < 1440) { // 24 hours
            long hours = minutesDiff / 60;
            dto.setTimestamp(hours + "h ago");
        } else {
            long days = minutesDiff / 1440;
            dto.setTimestamp(days + "d ago");
        }
        
        dto.setRead(message.isRead());
        
        if (message.getReceiver() != null) {
            dto.setReceiver(message.getReceiver().getUsername());
        }
        if (message.getGroupId() != null) {
            dto.setGroupId(message.getGroupId());
        }
        
        return dto;
    }
}
