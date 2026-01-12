package com.example.nutritionapp;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface NutritionApi {

    // Example using CalorieNinjas API
    // You'll need to get a free API key from https://calorieninjas.com/api
    @GET("nutrition")
    Call<List<NutritionItem>> searchFood(@Query("query") String foodName);
}