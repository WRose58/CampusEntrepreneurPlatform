package com.example.campusentrepreneurplatform;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class NotificationsActivity extends AppCompatActivity {

    private Button btnClearNotifications;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        btnClearNotifications = findViewById(R.id.btnClearNotifications);

        btnClearNotifications.setOnClickListener(v ->
                Toast.makeText(
                        NotificationsActivity.this,
                        "All notifications cleared",
                        Toast.LENGTH_SHORT
                ).show());
    }
}