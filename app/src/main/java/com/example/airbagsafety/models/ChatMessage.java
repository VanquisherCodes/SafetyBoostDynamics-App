package com.example.airbagsafety.models;

import java.util.Date;

public class ChatMessage {
    private String message;
    private boolean isUser;
    private Date timestamp;

    public ChatMessage(String message, boolean isUser) {
        this.message = message;
        this.isUser = isUser;
        this.timestamp = new Date();
    }

    public String getMessage() {
        return message;
    }

    public boolean isUser() {
        return isUser;
    }

    public Date getTimestamp() {
        return timestamp;
    }
} 