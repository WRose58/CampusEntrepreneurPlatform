package com.example.campusentrepreneurplatform;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private Button btnAnalytics;
    private Button btnReports;
    private Button btnSettings;
    private Button btnCharts;
    private Button btnNotifications;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Buttons
        btnAnalytics = findViewById(R.id.btnAnalytics);
        btnReports = findViewById(R.id.btnReports);
        btnSettings = findViewById(R.id.btnSettings);
        btnCharts = findViewById(R.id.btnCharts);
        btnNotifications = findViewById(R.id.btnNotifications);

        // Open Analytics
        btnAnalytics.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, AnalyticsActivity.class);
            startActivity(intent);
        });

        // Open Reports
        btnReports.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ReportsActivity.class);
            startActivity(intent);
        });

        // Open Settings
        btnSettings.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, SettingsActivity.class);
            startActivity(intent);
        });

        // Open Charts
        btnCharts.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, ChartsActivity.class);
            startActivity(intent);
        });

        // Open Notifications
        btnNotifications.setOnClickListener(v -> {
            Intent intent = new Intent(DashboardActivity.this, NotificationsActivity.class);
            startActivity(intent);
        });
    }
}