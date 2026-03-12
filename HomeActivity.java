package com.rit.kolhapureateries;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;

public class HomeActivity extends AppCompatActivity {

    private RecyclerView rvCategories, rvPopularItems;
    private SearchView searchView;
    private ImageView ivCart;
    private FirebaseAuth mAuth;
    private DatabaseReference dbRef;

    // Food categories
    private final String[] CATEGORIES = {"Pizza", "Burger", "Steak", "Chicken", "Desserts", "Drinks"};
    private final int[]    CAT_ICONS  = {
        R.drawable.ic_pizza, R.drawable.ic_burger, R.drawable.ic_steak,
        R.drawable.ic_chicken, R.drawable.ic_dessert, R.drawable.ic_drink
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        mAuth  = FirebaseAuth.getInstance();
        dbRef  = FirebaseDatabase.getInstance().getReference("foodItems");

        rvCategories   = findViewById(R.id.rvCategories);
        rvPopularItems = findViewById(R.id.rvPopularItems);
        searchView     = findViewById(R.id.searchView);
        ivCart         = findViewById(R.id.ivCart);

        setupCategories();
        loadPopularItems();

        // Cart button
        ivCart.setOnClickListener(v ->
            startActivity(new Intent(HomeActivity.this, CartActivity.class))
        );

        // Search
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchFoodItems(query);
                return true;
            }
            @Override
            public boolean onQueryTextChange(String newText) { return false; }
        });
    }

    private void setupCategories() {
        rvCategories.setLayoutManager(new GridLayoutManager(this, 3));
        // CategoryAdapter would be set here
        // rvCategories.setAdapter(new CategoryAdapter(this, CATEGORIES, CAT_ICONS));
    }

    private void loadPopularItems() {
        rvPopularItems.setLayoutManager(new LinearLayoutManager(this));
        dbRef.orderByChild("rating").limitToLast(10)
            .addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot snapshot) {
                    // Populate RecyclerView with food items from Firebase
                    // FoodItemAdapter adapter = new FoodItemAdapter(items);
                    // rvPopularItems.setAdapter(adapter);
                }
                @Override
                public void onCancelled(DatabaseError error) {
                    Toast.makeText(HomeActivity.this,
                        "Failed to load items", Toast.LENGTH_SHORT).show();
                }
            });
    }

    private void searchFoodItems(String query) {
        dbRef.orderByChild("name").startAt(query).endAt(query + "\uf8ff")
            .addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot snapshot) {
                    // Update RecyclerView with search results
                }
                @Override
                public void onCancelled(DatabaseError error) {}
            });
    }
}
