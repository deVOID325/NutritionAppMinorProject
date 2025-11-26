package com.example.nutritionapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/*
 * DailyActivity: displays today's total calories (very simple for now)
 */
public class DailyActivity extends AppCompatActivity {

    private TextView tvTotalCalories;
    private static final String PREF_NAME = "NutritionPrefs";
    private static final String KEY_TODAY_CALORIES = "today_calories";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily);

        tvTotalCalories = findViewById(R.id.tvTotalCalories);

        SharedPreferences prefs = getSharedPreferences(PREF_NAME, MODE_PRIVATE);
        int total = prefs.getInt(KEY_TODAY_CALORIES, 0);
        tvTotalCalories.setText(total + " kcal");
    }
}
