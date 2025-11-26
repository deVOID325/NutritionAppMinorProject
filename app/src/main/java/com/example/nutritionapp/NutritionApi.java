package com.example.nutritionapp;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.Query;

public interface NutritionApi {

    // /v1/nutrition?query=apple
    @GET("v1/nutrition")
    Call<List<NutritionItem>> getNutrition(
            @Header("X-RapidAPI-Key") String apiKey,
            @Header("X-RapidAPI-Host") String host,
            @Query("query") String query
    );
}
