package com.example.pr15_sommer_23101;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        findViewById(R.id.firebtn).setOnClickListener(v -> {
            startActivity(new Intent(this, FireActivity.class));
        });

        ImageView btnHamburger = findViewById(R.id.btnHamburger);
        btnHamburger.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MenuActivity.class);
            startActivity(intent);
        });
        ImageView logoBottom = findViewById(R.id.logo_bottom);
        ImageView LogoBtn = findViewById(R.id.LogoBtn);
        LogoBtn.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        logoBottom.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intent);
        });

        ImageView ListenBtn = findViewById(R.id.ListenBtn);
        ListenBtn.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, PlayerActivity.class);
            startActivity(intent);
        });
        findViewById(R.id.btnClose).setOnClickListener(v -> finish());
    }
}