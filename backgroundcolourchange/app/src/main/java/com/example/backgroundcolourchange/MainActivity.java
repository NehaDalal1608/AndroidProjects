package com.example.backgroundcolourchange;   // change if your package is different

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    LinearLayout mainLayout;
    Button btnRed, btnGreen, btnYellow;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.mainLayout);
        btnRed = findViewById(R.id.btnRed);
        btnGreen = findViewById(R.id.btnGreen);
        btnYellow = findViewById(R.id.btnYellow);

        btnRed.setOnClickListener(v ->
                mainLayout.setBackgroundColor(Color.RED));

        btnGreen.setOnClickListener(v ->
                mainLayout.setBackgroundColor(Color.GREEN));

        btnYellow.setOnClickListener(v ->
                mainLayout.setBackgroundColor(Color.YELLOW));
    }
}
