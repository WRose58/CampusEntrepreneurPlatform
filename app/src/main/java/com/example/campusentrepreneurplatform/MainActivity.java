package com.example.campusentrepreneurplatform;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnOpenLoyalty = findViewById(R.id.btnOpenLoyalty);
        Button btnOpenCollaboration = findViewById(R.id.btnOpenCollaboration);

        btnOpenLoyalty.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoyaltyActivity.class);
            startActivity(intent);
        });

        btnOpenCollaboration.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CollaborationActivity.class);
            startActivity(intent);
        });
    }
}
