package com.example.moodtracker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText moodInput;
    private Button submitButton;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize UI components
        moodInput = findViewById(R.id.moodInput);
        submitButton = findViewById(R.id.submitButton);
        resultText = findViewById(R.id.resultText);

        // Set Click Listener
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateMood();
            }
        });
    }

    private void updateMood() {
        String mood = moodInput.getText().toString().trim();

        if (mood.isEmpty()) {
            resultText.setText("Please enter a mood!");
            moodInput.setError("Field cannot be empty");
        } else {
            resultText.setText("Today is a " + mood + " day!");
            moodInput.setText("");
        }
    }
}