package com.example.zadanie5;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Switch swPremium = findViewById(R.id.switchPremium);
        Button btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            boolean isPremium = swPremium.isChecked();

            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("premium", isPremium);
            startActivity(intent);
        });
    }
}
