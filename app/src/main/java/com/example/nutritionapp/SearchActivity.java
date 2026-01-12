package com.example.nutritionapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SearchActivity extends AppCompatActivity {

    private EditText searchInput;
    private Button btnSearch;
    private RecyclerView recyclerView;
    private SearchAdapter searchAdapter;
    private List<NutritionItem> searchResults;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        // Initialize views
        searchInput = findViewById(R.id.searchInput);
        btnSearch = findViewById(R.id.btnSearch);
        recyclerView = findViewById(R.id.searchRecyclerView);

        // Setup RecyclerView
        searchResults = new ArrayList<>();
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        searchAdapter = new SearchAdapter(searchResults);
        recyclerView.setAdapter(searchAdapter);

        // Handle barcode value if passed from ScanActivity
        String barcodeValue = getIntent().getStringExtra("barcode_value");
        if (barcodeValue != null && !barcodeValue.isEmpty()) {
            searchInput.setText(barcodeValue);
            performSearch(barcodeValue);
        }

        // Search button click
        btnSearch.setOnClickListener(v -> {
            String query = searchInput.getText().toString().trim();
            if (!query.isEmpty()) {
                performSearch(query);
            } else {
                Toast.makeText(this, "Please enter a search term", Toast.LENGTH_SHORT).show();
            }
        });

        // Item click listener - open details or add to daily
        searchAdapter.setOnItemClickListener(item -> {
            // For now, just show a toast with the item name
            // You can implement DetailActivity later if needed
            Toast.makeText(this, "Selected: " + item.getName(), Toast.LENGTH_SHORT).show();

            // TODO: Uncomment below when you have DetailActivity
            // Intent intent = new Intent(SearchActivity.this, DetailActivity.class);
            // intent.putExtra("item_name", item.getName());
            // intent.putExtra("item_calories", item.getCalories());
            // startActivity(intent);
        });
    }

    private void performSearch(String query) {
        Toast.makeText(this, "Searching for: " + query, Toast.LENGTH_SHORT).show();

        // Call your nutrition API here
        NutritionApi api = RetrofitClient.getClient().create(NutritionApi.class);

        Call<List<NutritionItem>> call = api.searchFood(query);
        call.enqueue(new Callback<List<NutritionItem>>() {
            @Override
            public void onResponse(Call<List<NutritionItem>> call, Response<List<NutritionItem>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    searchResults.clear();
                    searchResults.addAll(response.body());
                    searchAdapter.notifyDataSetChanged();

                    if (searchResults.isEmpty()) {
                        Toast.makeText(SearchActivity.this, "No results found", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(SearchActivity.this, "Search failed", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<NutritionItem>> call, Throwable t) {
                Toast.makeText(SearchActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}