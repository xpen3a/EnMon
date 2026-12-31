package com.example.enmon;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.enmon.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.watchStatBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Statistics.class);
            startActivity(intent);});
        binding.settingsBtn.setOnClickListener(v -> {
            Intent intent1 = new Intent(MainActivity.this, Settings.class);
            startActivity(intent1);});
        binding.blueFind.setOnClickListener(v -> {
            Intent intent2 = new Intent(MainActivity.this, BlueFind.class);
            startActivity(intent2);
        });
    }
}
