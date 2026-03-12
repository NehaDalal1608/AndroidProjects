package com.example.backgroundimagechange;   // change if needed

import android.os.Bundle;
import android.widget.Button;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    FrameLayout mainLayout;
    Button btnImg1, btnImg2, btnImg3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.mainLayout);
        btnImg1 = findViewById(R.id.btnImg1);
        btnImg2 = findViewById(R.id.btnImg2);
        btnImg3 = findViewById(R.id.btnImg3);

        btnImg1.setOnClickListener(v ->
                mainLayout.setBackgroundResource(R.drawable.image1));

        btnImg2.setOnClickListener(v ->
                mainLayout.setBackgroundResource(R.drawable.image4));

        btnImg3.setOnClickListener(v ->
                mainLayout.setBackgroundResource(R.drawable.image3));
    }
}
