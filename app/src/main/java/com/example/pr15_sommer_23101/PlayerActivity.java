package com.example.pr15_sommer_23101;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PlayerActivity extends AppCompatActivity {
    ImageView btnPlay, btnBack;
    boolean isPlaying = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        btnPlay = findViewById(R.id.btnPlayPause);
        btnBack = findViewById(R.id.btnBackToMain);

        btnBack.setOnClickListener(v -> finish());

        btnPlay.setOnClickListener(v -> {
            if (!isPlaying) {
                btnPlay.setImageResource(android.R.drawable.ic_media_pause);
                Toast.makeText(this, "Воспроизведение...", Toast.LENGTH_SHORT).show();
            } else {
                btnPlay.setImageResource(android.R.drawable.ic_media_play);
            }
            isPlaying = !isPlaying;
        });
    }
}