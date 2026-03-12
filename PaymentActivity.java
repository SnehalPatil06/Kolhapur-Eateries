package com.rit.kolhapureateries;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.*;
import java.util.HashMap;
import java.util.Map;

public class PaymentActivity extends AppCompatActivity {

    private RadioGroup rgPaymentMethod;
    private RadioButton rbAmazonPay, rbPaytm, rbGooglePay, rbPhonePay, rbCOD;
    private Button btnConfirmPayment;
    private TextView tvOrderTotal;
    private EditText etDeliveryAddress;
    private FirebaseAuth mAuth;
    private DatabaseReference ordersRef;
    private double totalPrice;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        mAuth     = FirebaseAuth.getInstance();
        ordersRef = FirebaseDatabase.getInstance().getReference("orders");
        totalPrice = getIntent().getDoubleExtra("totalPrice", 0.0);

        tvOrderTotal      = findViewById(R.id.tvOrderTotal);
        rgPaymentMethod   = findViewById(R.id.rgPaymentMethod);
        rbAmazonPay       = findViewById(R.id.rbAmazonPay);
        rbPaytm           = findViewById(R.id.rbPaytm);
        rbGooglePay       = findViewById(R.id.rbGooglePay);
        rbPhonePay        = findViewById(R.id.rbPhonePay);
        rbCOD             = findViewById(R.id.rbCOD);
        etDeliveryAddress = findViewById(R.id.etDeliveryAddress);
        btnConfirmPayment = findViewById(R.id.btnConfirmPayment);

        tvOrderTotal.setText("Total: ₹ " + String.format("%.2f", totalPrice));

        btnConfirmPayment.setOnClickListener(v -> confirmOrder());
    }

    private void confirmOrder() {
        String address = etDeliveryAddress.getText().toString().trim();
        if (address.isEmpty()) {
            etDeliveryAddress.setError("Delivery address required");
            return;
        }

        int selectedId = rgPaymentMethod.getCheckedRadioButtonId();
        if (selectedId == -1) {
            Toast.makeText(this, "Please select a payment method", Toast.LENGTH_SHORT).show();
            return;
        }

        String paymentMethod = ((RadioButton) findViewById(selectedId)).getText().toString();
        String userId = mAuth.getCurrentUser().getUid();
        String orderId = ordersRef.push().getKey();

        Map<String, Object> order = new HashMap<>();
        order.put("userId",        userId);
        order.put("totalPrice",    totalPrice);
        order.put("paymentMethod", paymentMethod);
        order.put("deliveryAddress", address);
        order.put("status",        "Pending");
        order.put("timestamp",     System.currentTimeMillis());

        ordersRef.child(orderId).setValue(order)
            .addOnSuccessListener(unused -> {
                Toast.makeText(this, "Order placed successfully! 🎉", Toast.LENGTH_LONG).show();
                // Clear cart and go to order tracking
                finish();
            })
            .addOnFailureListener(e ->
                Toast.makeText(this, "Order failed: " + e.getMessage(), Toast.LENGTH_SHORT).show()
            );
    }
}
