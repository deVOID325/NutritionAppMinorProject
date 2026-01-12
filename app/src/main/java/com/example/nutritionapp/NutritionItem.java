package com.example.nutritionapp;

public class NutritionItem {
    private String name;
    private float calories;
    private String barcode;

    public NutritionItem() {
        // Empty constructor for Retrofit/GSON
    }

    public NutritionItem(String name, float calories) {
        this.name = name;
        this.calories = calories;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getCalories() {
        return calories;
    }

    public void setCalories(float calories) {
        this.calories = calories;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }
}