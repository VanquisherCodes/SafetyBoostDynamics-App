package com.example.airbagsafety.activities;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.airbagsafety.R;
import com.example.airbagsafety.models.ChatMessage;
import com.example.airbagsafety.network.GptService;
import com.example.airbagsafety.utils.ChatHistoryManager;

public class ChatbotActivity extends AppCompatActivity {

    private EditText userInput;
    private Button sendButton;
    private TextView chatOutput;
    private ProgressBar progressBar;
    private ChatHistoryManager chatHistory;
    private GptService gptService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatbot);

        // Set up toolbar with back button
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("AI Chatbot");
        }

        // Initialize components
        userInput = findViewById(R.id.userInput);
        sendButton = findViewById(R.id.sendButton);
        chatOutput = findViewById(R.id.chatOutput);
        progressBar = findViewById(R.id.progressBar);
        chatHistory = new ChatHistoryManager(this);
        gptService = new GptService();

        // Load existing chat history
        updateChatDisplay();

        sendButton.setOnClickListener(v -> {
            String input = userInput.getText().toString().trim();
            if (!input.isEmpty()) {
                // Add user message to history
                ChatMessage userMessage = new ChatMessage(input, true);
                chatHistory.addMessage(userMessage);
                updateChatDisplay();

                // Clear input field
                userInput.setText("");

                // Show loading indicator
                progressBar.setVisibility(View.VISIBLE);
                sendButton.setEnabled(false);

                // Get GPT response on background thread
                new Thread(() -> {
                    try {
                        String response = gptService.getResponse(input, chatHistory.getFormattedHistory());
                        
                        // Add bot response to history
                        ChatMessage botMessage = new ChatMessage(response, false);
                        chatHistory.addMessage(botMessage);
                        
                        // Update UI on main thread
                        runOnUiThread(() -> {
                            updateChatDisplay();
                            progressBar.setVisibility(View.GONE);
                            sendButton.setEnabled(true);
                        });
                    } catch (Exception e) {
                        runOnUiThread(() -> {
                            Toast.makeText(ChatbotActivity.this, 
                                "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                            progressBar.setVisibility(View.GONE);
                            sendButton.setEnabled(true);
                        });
                    }
                }).start();
            }
        });
    }

    private void updateChatDisplay() {
        StringBuilder display = new StringBuilder();
        for (ChatMessage message : chatHistory.getMessages()) {
            display.append(message.isUser() ? "You: " : "Bot: ")
                  .append(message.getMessage())
                  .append("\n\n");
        }
        chatOutput.setText(display.toString());
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            onBackPressed();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
} 