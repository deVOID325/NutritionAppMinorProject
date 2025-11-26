package com.example.nutritionapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

/*
 * ScanActivity: launch ScannerActivity or manual entry (SearchActivity)
 */
public class ScanActivity extends AppCompatActivity {

    private Button btnStartScanner, btnManual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan);

        btnStartScanner = findViewById(R.id.btnStartScanner);
        btnManual = findViewById(R.id.btnManualCode);

        btnStartScanner.setOnClickListener(v -> startActivity(new Intent(ScanActivity.this, ScannerActivity.class)));

        btnManual.setOnClickListener(v -> {
            Intent i = new Intent(ScanActivity.this, SearchActivity.class);
            i.putExtra("manual_barcode", true);
            startActivity(i);
        });
    }
}
