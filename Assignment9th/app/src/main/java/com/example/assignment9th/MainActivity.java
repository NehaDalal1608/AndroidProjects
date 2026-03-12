package com.example.assignment9th;   // change if your package differs

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.PopupMenu;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    Button btnAlert, btnPopup, btnToast;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinnerOptions);
        btnAlert = findViewById(R.id.btnAlert);
        btnPopup = findViewById(R.id.btnPopup);
        btnToast = findViewById(R.id.btnToast);

        // ---------- SPINNER ----------
        String[] items = {"Select City", "Mumbai", "Pune", "Delhi", "Bangalore"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                items
        );

        spinner.setAdapter(adapter);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (position != 0) {
                    String selected = parent.getItemAtPosition(position).toString();
                    Toast.makeText(MainActivity.this,
                            "City chosen: " + selected,
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // ---------- ALERT DIALOG ----------
        btnAlert.setOnClickListener(v -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Exit Confirmation")
                    .setMessage("Are you sure you want to close this dialog?")
                    .setIcon(android.R.drawable.ic_dialog_alert)
                    .setPositiveButton("Confirm", (dialog, which) ->
                            Toast.makeText(MainActivity.this,
                                    "Action confirmed",
                                    Toast.LENGTH_SHORT).show())
                    .setNegativeButton("Cancel", (dialog, which) ->
                            Toast.makeText(MainActivity.this,
                                    "Cancelled",
                                    Toast.LENGTH_SHORT).show())
                    .show();
        });

        // ---------- POPUP MENU ----------
        btnPopup.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(MainActivity.this, btnPopup);

            popup.getMenu().add("Profile");
            popup.getMenu().add("Settings");
            popup.getMenu().add("Logout");

            popup.setOnMenuItemClickListener(item -> {
                Toast.makeText(MainActivity.this,
                        item.getTitle() + " clicked",
                        Toast.LENGTH_SHORT).show();
                return true;
            });

            popup.show();
        });

        // ---------- TOAST ----------
        btnToast.setOnClickListener(v ->
                Toast.makeText(MainActivity.this,
                        "Welcome! This is a custom toast.",
                        Toast.LENGTH_LONG).show());
    }
}