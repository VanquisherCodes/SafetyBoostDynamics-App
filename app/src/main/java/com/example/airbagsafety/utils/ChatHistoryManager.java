package com.example.airbagsafety.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import com.example.airbagsafety.models.ChatMessage;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ChatHistoryManager {
    private static final String PREF_NAME = "chat_history";
    private static final String KEY_MESSAGES = "messages";
    private static final int MAX_HISTORY_SIZE = 100; // Limit history size

    private final SharedPreferences preferences;
    private final Gson gson;
    private List<ChatMessage> messages;

    public ChatHistoryManager(Context context) {
        preferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
        loadMessages();
    }

    private void loadMessages() {
        String json = preferences.getString(KEY_MESSAGES, "[]");
        Type type = new TypeToken<ArrayList<ChatMessage>>(){}.getType();
        messages = gson.fromJson(json, type);
        if (messages == null) {
            messages = new ArrayList<>();
        }
    }

    private void saveMessages() {
        String json = gson.toJson(messages);
        preferences.edit().putString(KEY_MESSAGES, json).apply();
    }

    public void addMessage(ChatMessage message) {
        messages.add(message);
        if (messages.size() > MAX_HISTORY_SIZE) {
            messages.remove(0); // Remove oldest message
        }
        saveMessages();
    }

    public List<ChatMessage> getMessages() {
        return new ArrayList<>(messages);
    }

    public void clearHistory() {
        messages.clear();
        saveMessages();
    }

    public String getFormattedHistory() {
        StringBuilder history = new StringBuilder();
        for (ChatMessage message : messages) {
            history.append(message.isUser() ? "User: " : "Assistant: ")
                  .append(message.getMessage())
                  .append("\n");
        }
        return history.toString();
    }
} 