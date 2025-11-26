package com.example.nutritionapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.SearchView;
import android.widget.TextView;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/*
 * SearchActivity: handles search view and API calls
 */
public class SearchActivity extends AppCompatActivity {

    private SearchView searchView;
    private TextView tvSearchHint;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        searchView = findViewById(R.id.searchView);
        tvSearchHint = findViewById(R.id.tvSearchHint);

        // If launched with manual_barcode flag, you can show an input UI - for now same behavior.
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {

                tvSearchHint.setText("Searching...");

                NutritionApi api = RetrofitClient.getInstance().create(NutritionApi.class);

                String apiKey = "YOUR_RAPIDAPI_KEY"; // replace with your key
                String host = "nutrition-by-api-ninjas.p.rapidapi.com";

                api.getNutrition(apiKey, host, query).enqueue(new Callback<List<NutritionItem>>() {
                    @Override
                    public void onResponse(Call<List<NutritionItem>> call, Response<List<NutritionItem>> response) {
                        if (response.isSuccessful() && response.body() != null && !response.body().isEmpty()) {
                            NutritionItem item = response.body().get(0);
                            String out = "Food: " + item.name +
                                    "\nCalories: " + item.calories +
                                    "\nProtein: " + item.protein_g + " g" +
                                    (item.serving_size_g > 0 ? "\nServing: " + item.serving_size_g + " g" : "");
                            tvSearchHint.setText(out);
                        } else {
                            tvSearchHint.setText("No data found for: " + query);
                        }
                    }

                    @Override
                    public void onFailure(Call<List<NutritionItem>> call, Throwable t) {
                        tvSearchHint.setText("Error: " + t.getMessage());
                    }
                });

                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                // optional: provide suggestions
                return false;
            }
        });
    }
}
