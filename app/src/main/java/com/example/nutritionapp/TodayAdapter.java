package com.example.nutritionapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.nutritionapp.database.FoodEntry;

import java.util.List;
import java.util.Locale;

public class TodayAdapter extends RecyclerView.Adapter<TodayAdapter.ViewHolder> {

    private final List<FoodEntry> list;
    private final DeleteListener listener;

    public interface DeleteListener {
        void onDelete(FoodEntry entry);
    }

    public TodayAdapter(List<FoodEntry> list, DeleteListener listener) {
        this.list = list;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_today, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int i) {
        FoodEntry f = list.get(i);
        h.name.setText(f.name);
        h.calories.setText(String.format(Locale.getDefault(), "%.0f kcal", f.calories));

        h.delete.setOnClickListener(v -> listener.onDelete(f));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, calories;
        ImageButton delete;

        public ViewHolder(@NonNull View v) {
            super(v);
            name = v.findViewById(R.id.foodName);
            calories = v.findViewById(R.id.foodCal);
            delete = v.findViewById(R.id.btnDelete);
        }
    }
}