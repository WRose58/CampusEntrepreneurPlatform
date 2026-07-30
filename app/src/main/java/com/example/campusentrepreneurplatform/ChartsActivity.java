package com.example.campusentrepreneurplatform;

import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.util.ArrayList;

public class ChartsActivity extends AppCompatActivity {

    private LineChart lineChart;
    private BarChart barChart;
    private PieChart pieChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_charts);

        lineChart = findViewById(R.id.lineChart);
        barChart = findViewById(R.id.barChart);
        pieChart = findViewById(R.id.pieChart);

        setupLineChart();
        setupBarChart();
        setupPieChart();
    }

    // ==========================
    // Monthly Sales Line Chart
    // ==========================
    private void setupLineChart() {

        ArrayList<Entry> entries = new ArrayList<>();

        entries.add(new Entry(1, 12000));
        entries.add(new Entry(2, 15000));
        entries.add(new Entry(3, 17000));
        entries.add(new Entry(4, 19000));
        entries.add(new Entry(5, 23000));
        entries.add(new Entry(6, 26000));

        LineDataSet dataSet = new LineDataSet(entries, "Monthly Sales");

        dataSet.setColor(Color.parseColor("#6200EE"));
        dataSet.setCircleColor(Color.parseColor("#6200EE"));
        dataSet.setLineWidth(3f);
        dataSet.setCircleRadius(5f);
        dataSet.setValueTextSize(11f);

        LineData lineData = new LineData(dataSet);

        lineChart.setData(lineData);

        Description description = new Description();
        description.setText("");

        lineChart.setDescription(description);
        lineChart.animateX(1500, Easing.EaseInOutQuart);
        lineChart.invalidate();
    }

    // ==========================
    // Customer Growth Bar Chart
    // ==========================
    private void setupBarChart() {

        ArrayList<BarEntry> entries = new ArrayList<>();

        entries.add(new BarEntry(1, 15));
        entries.add(new BarEntry(2, 22));
        entries.add(new BarEntry(3, 30));
        entries.add(new BarEntry(4, 40));
        entries.add(new BarEntry(5, 48));
        entries.add(new BarEntry(6, 60));

        BarDataSet dataSet = new BarDataSet(entries, "New Customers");

        dataSet.setColor(Color.parseColor("#03DAC5"));
        dataSet.setValueTextSize(11f);

        BarData data = new BarData(dataSet);

        barChart.setData(data);

        Description description = new Description();
        description.setText("");

        barChart.setDescription(description);
        barChart.animateY(1500);
        barChart.invalidate();
    }

    // ==========================
    // Sales by Category Pie Chart
    // ==========================
    private void setupPieChart() {

        ArrayList<PieEntry> entries = new ArrayList<>();

        entries.add(new PieEntry(40f, "Drinks"));
        entries.add(new PieEntry(25f, "Snacks"));
        entries.add(new PieEntry(20f, "Stationery"));
        entries.add(new PieEntry(15f, "Electronics"));

        PieDataSet dataSet = new PieDataSet(entries, "Categories");

        ArrayList<Integer> colors = new ArrayList<>();

        colors.add(Color.parseColor("#6200EE"));
        colors.add(Color.parseColor("#03DAC5"));
        colors.add(Color.parseColor("#BB86FC"));
        colors.add(Color.parseColor("#FF9800"));

        dataSet.setColors(colors);

        dataSet.setValueTextSize(12f);

        PieData pieData = new PieData(dataSet);

        pieChart.setData(pieData);

        Description description = new Description();
        description.setText("");

        pieChart.setDescription(description);
        pieChart.setCenterText("Sales");
        pieChart.setCenterTextSize(18f);
        pieChart.animateY(1500);
        pieChart.invalidate();
    }
}