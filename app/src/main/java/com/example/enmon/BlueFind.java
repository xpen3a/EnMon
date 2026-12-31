package com.example.enmon;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.enmon.databinding.BlueFindBinding;

public class BlueFind extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        BlueFindBinding binding = BlueFindBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.getBackBtn.setOnClickListener(v -> {
            Intent intent = new Intent(BlueFind.this, MainActivity.class);
            startActivity(intent);});
    }
}
