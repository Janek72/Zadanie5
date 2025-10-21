package com.example.zadanie5;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        TextView tvStatus = findViewById(R.id.tvStatus);

        boolean premium = getIntent().getBooleanExtra("premium", false);

        if (premium) {
            tvStatus.setText("Ustawienia premium: Włączone");
        } else {
            tvStatus.setText("Ustawienia premium: Wyłączone");
        }
    }
}
