package com.example.enmon;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.enmon.databinding.StatisticsBinding;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.example.enmon.channels.History;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;

public class Statistics extends AppCompatActivity {

    StatisticsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = StatisticsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setPieChart();
        setupLineChart();

        binding.getBackBtn.setOnClickListener(v -> {
            Intent intent = new Intent(Statistics.this, MainActivity.class);
            startActivity(intent);
        });
    }
    private float sum(int[] values) {
        float total = 0;
        for (int v: values) total += v;
        return total;
    }

    private void setPieChart() {

        int count = History.get().channelCount();

        ArrayList<PieEntry> entries = new ArrayList<>();

        for (int ch = 1; ch <= count; ch++) {
            float total = sum(History.get().minutesOf(ch));
            entries.add(new PieEntry(total,  History.get().channelName(ch), null, null));
        }
        PieDataSet dataSet = new PieDataSet(entries, "Power, mWh");

         dataSet.setColors(Arrays.asList(Color.BLUE, Color.GREEN, Color.RED, Color.YELLOW));

         dataSet.setValueTextSize(12f);
         dataSet.setSliceSpace(3f);

        PieData pieData = new PieData(dataSet);

        binding.pieChart.setData(pieData);

        binding.pieChart.getDescription().setEnabled(false);

        binding.pieChart.setDrawHoleEnabled(true);
        binding.pieChart.setHoleRadius(45f);
        binding.pieChart.setCenterText("Power");
        binding.pieChart.setRotationEnabled(false);

        binding.pieChart.animateY(1000);
        binding.pieChart.invalidate();
    }
    private void setupLineChart(){

        int count = History.get().channelCount();
        int[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};

        List<ILineDataSet> sets = new ArrayList<>();
        for (int ch = 1; ch <= count; ch++) {
            int color = colors[(ch - 1) % colors.length];
            sets.add(createDataSet(History.get().minutesOf(ch), History.get().channelName(ch), color));
        }

        LineData lineData = new LineData(sets.toArray(new ILineDataSet[0]));

        binding.LineChart.setData(lineData);

        binding.LineChart.getDescription().setEnabled(false);
        binding.LineChart.getAxisRight().setEnabled(false);
        binding.LineChart.getLegend().setEnabled(true);

        binding.LineChart.invalidate();

        XAxis xAxis = binding.LineChart.getXAxis();

        xAxis.setGranularity(1f);
        xAxis.setGranularityEnabled(true);
//        xAxis.setValueFormatter(new IAxisValueFormatter() {
//            @Override
//            public String getFormattedValue(float value, AxisBase axis) {
//                return String.valueOf(Math.round(value));
//            }
//        });
    }
    private LineDataSet createDataSet(int[] values, String label, int color) {

        ArrayList<Entry> entries = new ArrayList<>();


        for (int i = 0; i < values.length; i++) {
            entries.add(new Entry(i, values[i], null, null));
        }
        LineDataSet dataSet = new LineDataSet(entries, label);

        dataSet.setColor(color);
        dataSet.setLineWidth(2f);

        return dataSet;
    }
}