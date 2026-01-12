package com.example.nutritionapp.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface FoodDao {

    @Insert
    void insert(FoodEntry entry);

    @Delete
    void delete(FoodEntry entry);

    @Query("SELECT * FROM food_entries WHERE timestamp BETWEEN :start AND :end")
    List<FoodEntry> getToday(long start, long end);

    @Query("SELECT * FROM food_entries ORDER BY timestamp DESC")
    List<FoodEntry> getAllEntries();
}