package com.example.enmon;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.enmon.databinding.SettingsBinding;

public class Settings extends AppCompatActivity {

    SettingsBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = SettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }

    private int setPriority(EditText field){
        String value = field.getText().toString();

        if (value.isEmpty()) {
            return 1;
        }

        try {
            int priority = Integer.parseInt(value);

            if (priority < 1|| priority > 4) {
                Toast.makeText(this,"Value of priority is 1-4. Priority will set on \"1\", you can change it.", Toast.LENGTH_LONG).show();
                return 1;
            }
            return priority;
        } catch (NumberFormatException e) {
            return 1;
        }
    }
}
