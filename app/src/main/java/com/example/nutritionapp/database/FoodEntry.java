package com.example.nutritionapp.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "food_entries")
public class FoodEntry {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;
    public float calories;
    public long timestamp;
}
