package com.example.campusentrepreneurplatform;

import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.XAxis;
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

        dataSet.setColor(Color.parseColor("#10B981"));
        dataSet.setCircleColor(Color.parseColor("#10B981"));
        dataSet.setCircleHoleColor(Color.WHITE);
        dataSet.setLineWidth(3f);
        dataSet.setCircleRadius(5f);
        dataSet.setDrawValues(false);
        dataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);

        LineData lineData = new LineData(dataSet);
        lineChart.setData(lineData);

        XAxis xAxis = lineChart.getXAxis();
        xAxis.setTextColor(Color.parseColor("#1F2937"));
        xAxis.setDrawGridLines(false);

        lineChart.getAxisLeft().setTextColor(Color.parseColor("#1F2937"));
        lineChart.getAxisLeft().setDrawGridLines(false);

        lineChart.getAxisRight().setEnabled(false);

        lineChart.getLegend().setTextColor(Color.parseColor("#1F2937"));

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

        dataSet.setColor(Color.parseColor("#10B981"));
        dataSet.setDrawValues(false);

        BarData data = new BarData(dataSet);
        data.setBarWidth(0.6f);

        barChart.setData(data);

        XAxis xAxis = barChart.getXAxis();
        xAxis.setTextColor(Color.parseColor("#1F2937"));
        xAxis.setDrawGridLines(false);

        barChart.getAxisLeft().setTextColor(Color.parseColor("#1F2937"));
        barChart.getAxisLeft().setDrawGridLines(false);

        barChart.getAxisRight().setEnabled(false);

        barChart.getLegend().setTextColor(Color.parseColor("#1F2937"));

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

        colors.add(Color.parseColor("#10B981"));
        colors.add(Color.parseColor("#34D399"));
        colors.add(Color.parseColor("#6EE7B7"));
        colors.add(Color.parseColor("#A7F3D0"));

        dataSet.setColors(colors);
        dataSet.setValueTextSize(12f);
        dataSet.setValueTextColor(Color.WHITE);

        PieData pieData = new PieData(dataSet);
        pieChart.setData(pieData);

        pieChart.setCenterText("Sales");
        pieChart.setCenterTextSize(18f);
        pieChart.setCenterTextColor(Color.parseColor("#1F2937"));

        pieChart.setHoleRadius(55f);
        pieChart.setTransparentCircleRadius(60f);

        pieChart.setEntryLabelColor(Color.DKGRAY);

        pieChart.getLegend().setTextColor(Color.parseColor("#1F2937"));

        Description description = new Description();
        description.setText("");

        pieChart.setDescription(description);

        pieChart.animateY(1500, Easing.EaseInOutQuart);
        pieChart.invalidate();
    }

}