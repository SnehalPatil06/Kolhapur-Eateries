package com.rit.kolhapureateries;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;
import java.util.ArrayList;
import java.util.List;

public class CartActivity extends AppCompatActivity {

    private RecyclerView rvCartItems;
    private TextView tvTotalPrice, tvItemCount;
    private Button btnProceedToPay;
    private FirebaseAuth mAuth;
    private DatabaseReference cartRef;
    private List<FoodItem> cartItems = new ArrayList<>();
    private double totalPrice = 0.0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        mAuth   = FirebaseAuth.getInstance();
        String userId = mAuth.getCurrentUser().getUid();
        cartRef = FirebaseDatabase.getInstance()
                    .getReference("carts").child(userId);

        rvCartItems     = findViewById(R.id.rvCartItems);
        tvTotalPrice    = findViewById(R.id.tvTotalPrice);
        tvItemCount     = findViewById(R.id.tvItemCount);
        btnProceedToPay = findViewById(R.id.btnProceedToPay);

        rvCartItems.setLayoutManager(new LinearLayoutManager(this));
        loadCartItems();

        btnProceedToPay.setOnClickListener(v -> {
            if (cartItems.isEmpty()) {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
                return;
            }
            Intent intent = new Intent(CartActivity.this, PaymentActivity.class);
            intent.putExtra("totalPrice", totalPrice);
            startActivity(intent);
        });
    }

    private void loadCartItems() {
        cartRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                cartItems.clear();
                totalPrice = 0.0;
                for (DataSnapshot itemSnap : snapshot.getChildren()) {
                    FoodItem item = itemSnap.getValue(FoodItem.class);
                    if (item != null) {
                        cartItems.add(item);
                        totalPrice += item.getPrice() * item.getQuantity();
                    }
                }
                tvTotalPrice.setText("₹ " + String.format("%.2f", totalPrice));
                tvItemCount.setText(cartItems.size() + " items");
                // CartAdapter adapter = new CartAdapter(cartItems, cartRef);
                // rvCartItems.setAdapter(adapter);
            }
            @Override
            public void onCancelled(DatabaseError error) {}
        });
    }

    // FoodItem model class (inner)
    public static class FoodItem {
        private String id, name, imageUrl;
        private double price;
        private int quantity;

        public FoodItem() {}

        public String getId()       { return id; }
        public String getName()     { return name; }
        public String getImageUrl() { return imageUrl; }
        public double getPrice()    { return price; }
        public int getQuantity()    { return quantity; }

        public void setId(String id)           { this.id = id; }
        public void setName(String name)       { this.name = name; }
        public void setImageUrl(String url)    { this.imageUrl = url; }
        public void setPrice(double price)     { this.price = price; }
        public void setQuantity(int quantity)  { this.quantity = quantity; }
    }
}
