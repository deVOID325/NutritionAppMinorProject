package com.example.nutritionapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class SearchAdapter extends RecyclerView.Adapter<SearchAdapter.ViewHolder> {

    private final List<NutritionItem> nutritionList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onClick(NutritionItem item);
    }

    public SearchAdapter(List<NutritionItem> nutritionList) {
        this.nutritionList = nutritionList;
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_search_result, parent, false);
        return new ViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        NutritionItem item = nutritionList.get(position);

        holder.foodName.setText(item.getName());
        holder.calories.setText(String.format(Locale.getDefault(), "Calories: %.0f", item.getCalories()));

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return nutritionList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView foodName, calories;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            foodName = itemView.findViewById(R.id.itemFoodName);
            calories = itemView.findViewById(R.id.itemCalories);
        }
    }
}