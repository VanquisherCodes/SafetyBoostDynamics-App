package com.example.airbagsafety.network;

import android.util.Log;
import com.example.airbagsafety.BuildConfig;
import org.json.JSONArray;
import org.json.JSONObject;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class GptService {
    private static final String TAG = "GptService";
    private static final String API_URL = "https://api.openai.com/v1/chat/completions";
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");
    private final OkHttpClient client = new OkHttpClient();

    public String getResponse(String userMessage, String chatHistory) {
        try {
            Log.d(TAG, "Preparing to send request to OpenAI API");
            
            // Check if API key is available
            if (BuildConfig.OPENAI_API_KEY == null || BuildConfig.OPENAI_API_KEY.isEmpty()) {
                Log.e(TAG, "OpenAI API key is missing or empty");
                return "I apologize, but the API key is not configured. Please check your configuration.";
            }
            
            String jsonBody = String.format(
                "{\"model\": \"gpt-3.5-turbo\", " +
                "\"messages\": [{\"role\": \"system\", \"content\": \"You are a helpful health and safety assistant for cyclists. Keep responses concise and focused on cycling safety, health, and emergency procedures.\"}, " +
                "{\"role\": \"user\", \"content\": \"%s\"}], " +
                "\"temperature\": 0.7, " +
                "\"max_tokens\": 150}",
                userMessage
            );
            
            Log.d(TAG, "Request body: " + jsonBody);

            RequestBody body = RequestBody.create(JSON, jsonBody);
            Request request = new Request.Builder()
                .url(API_URL)
                .addHeader("Authorization", "Bearer " + BuildConfig.OPENAI_API_KEY)
                .post(body)
                .build();

            Log.d(TAG, "Sending request to OpenAI API");
            
            try (Response response = client.newCall(request).execute()) {
                if (!response.isSuccessful()) {
                    String errorBody = response.body() != null ? response.body().string() : "No error body";
                    Log.e(TAG, "API request failed with code: " + response.code() + ", error: " + errorBody);
                    return "I apologize, but I'm having trouble connecting to my knowledge base. Error code: " + response.code();
                }

                String responseBody = response.body().string();
                Log.d(TAG, "Received response: " + responseBody);
                
                // Parse the JSON response
                JSONObject jsonResponse = new JSONObject(responseBody);
                JSONArray choices = jsonResponse.getJSONArray("choices");
                JSONObject firstChoice = choices.getJSONObject(0);
                JSONObject message = firstChoice.getJSONObject("message");
                String content = message.getString("content");
                
                Log.d(TAG, "Extracted content: " + content);
                return content;
            }
        } catch (Exception e) {
            Log.e(TAG, "Exception during API call", e);
            return "I apologize, but I'm having trouble processing your request: " + e.getMessage();
        }
    }
} 