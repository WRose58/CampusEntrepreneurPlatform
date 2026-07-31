package com.example.campusentrepreneurplatform;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Open Dashboard immediately
        Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
        startActivity(intent);

        // Close MainActivity so users can't return to it
        finish();
    }
}