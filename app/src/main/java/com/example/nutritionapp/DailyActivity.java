package com.example.nutritionapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.TextView;

import com.example.nutritionapp.database.AppDatabase;
import com.example.nutritionapp.database.FoodEntry;

import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class DailyActivity extends AppCompatActivity {

    private TextView totalCalories;
    private RecyclerView todayList;
    private AppDatabase db;
    private TodayAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_daily);

        totalCalories = findViewById(R.id.totalCalories);
        todayList = findViewById(R.id.todayList);

        db = AppDatabase.getInstance(this);

        loadToday();
    }

    private void loadToday() {
        long start = getStartOfDay();
        long end = getEndOfDay();

        List<FoodEntry> foods = db.foodDao().getToday(start, end);

        float total = 0;
        for (FoodEntry f : foods) {
            total += f.calories;
        }

        totalCalories.setText(String.format(Locale.getDefault(), "Total: %.0f kcal", total));

        adapter = new TodayAdapter(foods, entry -> {
            db.foodDao().delete(entry);
            loadToday(); // refresh
        });

        todayList.setLayoutManager(new LinearLayoutManager(this));
        todayList.setAdapter(adapter);
    }

    private long getStartOfDay() {
        Calendar c = Calendar.getInstance();
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        return c.getTimeInMillis();
    }

    private long getEndOfDay() {
        Calendar c = Calendar.getInstance();
        c.set(Calendar.HOUR_OF_DAY, 23);
        c.set(Calendar.MINUTE, 59);
        c.set(Calendar.SECOND, 59);
        return c.getTimeInMillis();
    }
}