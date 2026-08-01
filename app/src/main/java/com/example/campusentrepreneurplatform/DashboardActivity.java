package com.example.campusentrepreneurplatform;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    private Button btnAnalytics;
    private Button btnReports;
    private Button btnSettings;
    private Button btnCharts;
    private Button btnNotifications;

    private BarChart barChart;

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

        // Chart
        barChart = findViewById(R.id.barChart);
        setupBarChart();

        // Open Analytics
        btnAnalytics.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, AnalyticsActivity.class)));

        // Open Reports
        btnReports.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, ReportsActivity.class)));

        // Open Settings
        btnSettings.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, SettingsActivity.class)));

        // Open Charts
        btnCharts.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, ChartsActivity.class)));

        // Open Notifications
        btnNotifications.setOnClickListener(v ->
                startActivity(new Intent(DashboardActivity.this, NotificationsActivity.class)));
    }

    private void setupBarChart() {

        ArrayList<BarEntry> entries = new ArrayList<>();

        entries.add(new BarEntry(0, 1200));
        entries.add(new BarEntry(1, 1800));
        entries.add(new BarEntry(2, 1500));
        entries.add(new BarEntry(3, 2200));
        entries.add(new BarEntry(4, 2800));
        entries.add(new BarEntry(5, 3100));
        entries.add(new BarEntry(6, 2600));

        BarDataSet dataSet = new BarDataSet(entries, "Weekly Sales");

        dataSet.setColor(Color.parseColor("#10B981"));
        dataSet.setValueTextSize(10f);

        BarData data = new BarData(dataSet);
        data.setBarWidth(0.6f);

        barChart.setData(data);

        String[] days = {
                "Mon", "Tue", "Wed",
                "Thu", "Fri", "Sat", "Sun"
        };

        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(days));
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);

        barChart.getAxisRight().setEnabled(false);
        barChart.getAxisLeft().setDrawGridLines(false);

        Description description = new Description();
        description.setText("");
        barChart.setDescription(description);

        barChart.getLegend().setEnabled(false);

        barChart.animateY(1000);

        barChart.invalidate();
    }
}