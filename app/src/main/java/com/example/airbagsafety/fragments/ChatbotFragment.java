package com.example.airbagsafety.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.airbagsafety.R;
import com.example.airbagsafety.utils.ChatbotHelper;

public class ChatbotFragment extends Fragment {

    private EditText userInput;
    private Button sendButton;
    private TextView chatOutput;

    public ChatbotFragment() {}

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_chatbot, container, false);

        userInput = view.findViewById(R.id.userInput);
        sendButton = view.findViewById(R.id.sendButton);
        chatOutput = view.findViewById(R.id.chatOutput);

        sendButton.setOnClickListener(v -> {
            String input = userInput.getText().toString().trim();
            if (!input.isEmpty()) {
                String reply = ChatbotHelper.getResponse(input);
                chatOutput.append("\nYou: " + input);
                chatOutput.append("\nBot: " + reply + "\n");
                userInput.setText("");
            }
        });

        return view;
    }
}
