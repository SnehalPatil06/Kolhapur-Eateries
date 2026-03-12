package com.rit.kolhapureateries;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;
import com.google.firebase.storage.*;
import java.util.HashMap;
import java.util.Map;

public class ProducerActivity extends AppCompatActivity {

    private EditText etItemName, etItemPrice, etItemDescription;
    private Button btnUploadImage, btnAddItem;
    private ImageView ivItemPreview;
    private ListView lvPendingOrders;
    private FirebaseAuth mAuth;
    private DatabaseReference foodItemsRef, ordersRef;
    private StorageReference storageRef;
    private Uri selectedImageUri;
    private static final int PICK_IMAGE = 100;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_producer);

        mAuth        = FirebaseAuth.getInstance();
        foodItemsRef = FirebaseDatabase.getInstance().getReference("foodItems");
        ordersRef    = FirebaseDatabase.getInstance().getReference("orders");
        storageRef   = FirebaseStorage.getInstance().getReference("foodImages");

        etItemName        = findViewById(R.id.etItemName);
        etItemPrice       = findViewById(R.id.etItemPrice);
        etItemDescription = findViewById(R.id.etItemDescription);
        btnUploadImage    = findViewById(R.id.btnUploadImage);
        btnAddItem        = findViewById(R.id.btnAddItem);
        ivItemPreview     = findViewById(R.id.ivItemPreview);
        lvPendingOrders   = findViewById(R.id.lvPendingOrders);

        // Upload image
        btnUploadImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("image/*");
            startActivityForResult(intent, PICK_IMAGE);
        });

        // Add food item to Firebase
        btnAddItem.setOnClickListener(v -> addFoodItem());

        // Load pending orders
        loadPendingOrders();
    }

    private void addFoodItem() {
        String name  = etItemName.getText().toString().trim();
        String price = etItemPrice.getText().toString().trim();
        String desc  = etItemDescription.getText().toString().trim();

        if (name.isEmpty() || price.isEmpty()) {
            Toast.makeText(this, "Name and price are required", Toast.LENGTH_SHORT).show();
            return;
        }

        String producerId = mAuth.getCurrentUser().getUid();
        String itemId     = foodItemsRef.push().getKey();

        Map<String, Object> item = new HashMap<>();
        item.put("id",          itemId);
        item.put("name",        name);
        item.put("price",       Double.parseDouble(price));
        item.put("description", desc);
        item.put("producerId",  producerId);
        item.put("rating",      0.0);
        item.put("available",   true);

        if (selectedImageUri != null) {
            // Upload image to Firebase Storage first
            StorageReference imageRef = storageRef.child(itemId + ".jpg");
            imageRef.putFile(selectedImageUri)
                .addOnSuccessListener(taskSnapshot ->
                    imageRef.getDownloadUrl().addOnSuccessListener(uri -> {
                        item.put("imageUrl", uri.toString());
                        foodItemsRef.child(itemId).setValue(item);
                        clearForm();
                        Toast.makeText(this, "Item added successfully!", Toast.LENGTH_SHORT).show();
                    })
                );
        } else {
            foodItemsRef.child(itemId).setValue(item);
            clearForm();
            Toast.makeText(this, "Item added successfully!", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadPendingOrders() {
        String producerId = mAuth.getCurrentUser().getUid();
        ordersRef.orderByChild("producerId").equalTo(producerId)
            .addValueEventListener(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot snapshot) {
                    // Populate pending orders list
                }
                @Override
                public void onCancelled(DatabaseError error) {}
            });
    }

    private void clearForm() {
        etItemName.setText("");
        etItemPrice.setText("");
        etItemDescription.setText("");
        ivItemPreview.setImageDrawable(null);
        selectedImageUri = null;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            selectedImageUri = data.getData();
            ivItemPreview.setImageURI(selectedImageUri);
        }
    }
}
