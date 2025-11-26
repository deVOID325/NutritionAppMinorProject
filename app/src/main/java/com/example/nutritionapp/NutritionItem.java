package com.example.nutritionapp;

// Simple POJO matching Nutrition-by-API-Ninjas response fields we use
public class NutritionItem {
    public String name;
    public float calories;
    public float serving_size_g;      // sometimes present
    public float fat_total_g;
    public float protein_g;
    public float carbohydrates_total_g;
}
