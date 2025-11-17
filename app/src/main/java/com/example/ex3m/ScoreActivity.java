package com.example.ex3m;


import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ScoreActivity extends AppCompatActivity {
    private TextView scoreTextView,gamesplayedTextView;
    private Button back;

    private TextView Name;
    String name;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // This line is correct, but the file it points to is likely missing or named incorrectly.
        setContentView(R.layout.score_layout);
        Name = findViewById(R.id.textView);
        name = getIntent().getStringExtra("NAME");
        Name.setText(name);
        scoreTextView = findViewById(R.id.totalCountID);
        gamesplayedTextView = findViewById(R.id.gamesPlayedID);
        back = findViewById(R.id.BackID);
        scoreTextView.setText("Total wins:"+MainActivity.count1);
        gamesplayedTextView.setText("games played:"+MainActivity.gamesPlayed);

        Intent mainAC = new Intent(ScoreActivity.this, MainActivity.class);
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(mainAC);
            }
        });

    }
}