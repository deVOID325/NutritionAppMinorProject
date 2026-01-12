package com.example.nutritionapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.nutritionapp.database.AppDatabase;
import com.example.nutritionapp.database.FoodEntry;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class HistoryActivity extends AppCompatActivity {

    private RecyclerView historyList;
    private AppDatabase db;
    private HistoryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        historyList = findViewById(R.id.historyList);
        db = AppDatabase.getInstance(this);

        loadHistory();
    }

    private void loadHistory() {
        List<HistoryItem> items = new ArrayList<>();

        // Load last 7 days of history
        for (int i = 0; i < 7; i++) {
            Calendar cal = Calendar.getInstance();
            cal.add(Calendar.DAY_OF_YEAR, -i);

            long start = getStart(cal);
            long end = getEnd(cal);

            List<FoodEntry> entries = db.foodDao().getToday(start, end);

            float total = 0f;
            for (FoodEntry e : entries) {
                total += e.calories;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("EEE, MMM d", Locale.getDefault());
            String dateStr = sdf.format(cal.getTime());

            items.add(new HistoryItem(dateStr, total));
        }

        adapter = new HistoryAdapter(items);
        historyList.setLayoutManager(new LinearLayoutManager(this));
        historyList.setAdapter(adapter);
    }

    private long getStart(Calendar c) {
        Calendar x = (Calendar) c.clone();
        x.set(Calendar.HOUR_OF_DAY, 0);
        x.set(Calendar.MINUTE, 0);
        x.set(Calendar.SECOND, 0);
        return x.getTimeInMillis();
    }

    private long getEnd(Calendar c) {
        Calendar x = (Calendar) c.clone();
        x.set(Calendar.HOUR_OF_DAY, 23);
        x.set(Calendar.MINUTE, 59);
        x.set(Calendar.SECOND, 59);
        return x.getTimeInMillis();
    }
}