package com.example.nutritionapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/*
 * MainActivity: shows today's calories and navigates to Scan, Search, Daily
 */
public class MainActivity extends AppCompatActivity {

    private TextView txtTodayCalories;
    private Button btnViewDaily;
    private View cardScan, cardSearch;

    private static final String PREF_NAME = "NutritionPrefs";
    private static final String KEY_TODAY_CALORIES = "today_calories";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtTodayCalories = findViewById(R.id.txtTodayCalories);
        btnViewDaily = findViewById(R.id.btnViewDaily);
        cardScan = findViewById(R.id.cardScan);
        cardSearch = findViewById(R.id.cardSearch);

        loadTodayCalories();

        cardScan.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, ScanActivity.class)));
        cardSearch.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, SearchActivity.class)));
        btnViewDaily.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, DailyActivity.class)));
    }

    private void loadTodayCalories() {
        SharedPreferences prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        int todaysCalories = prefs.getInt(KEY_TODAY_CALORIES, 0);
        txtTodayCalories.setText(todaysCalories + " kcal");
    }

    @Override
    protected void onResume() {
        super.onResume();
        // refresh when returning
        loadTodayCalories();
    }
}
