package com.example.realtimechat.dto;

import com.example.realtimechat.model.Message;

public class ChatMessage {
    private String content;
    private String sender;
    private String receiver;
    private String groupId;
    private Message.MessageType messageType;
    private String timestamp;
    private boolean isRead;
    
    // Constructors
    public ChatMessage() {}
    
    public ChatMessage(String content, String sender, String receiver) {
        this.content = content;
        this.sender = sender;
        this.receiver = receiver;
        this.messageType = Message.MessageType.TEXT;
    }
    
    public ChatMessage(String content, String sender, String groupId, Message.MessageType messageType) {
        this.content = content;
        this.sender = sender;
        this.groupId = groupId;
        this.messageType = messageType;
    }
    
    // Getters and Setters
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getSender() {
        return sender;
    }
    
    public void setSender(String sender) {
        this.sender = sender;
    }
    
    public String getReceiver() {
        return receiver;
    }
    
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }
    
    public String getGroupId() {
        return groupId;
    }
    
    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }
    
    public Message.MessageType getMessageType() {
        return messageType;
    }
    
    public void setMessageType(Message.MessageType messageType) {
        this.messageType = messageType;
    }
    
    public String getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
    
    public boolean isRead() {
        return isRead;
    }
    
    public void setRead(boolean read) {
        isRead = read;
    }
}
