package com.rit.kolhapureateries;

/**
 * Kolhapur Eateries — Food Distribution Service
 * K.E. Society's Rajarambapu Institute of Technology, Rajaramnagar
 *
 * Team:
 *   - Sujit Kate          (1803059)
 *   - Radhika Nibandhe    (1803020)
 *   - Sanket Kale         (1804025)
 *   - Snehal Patil        (1954011)
 *
 * Mentor: Prof. Varsha Lokare
 */

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    private FirebaseAuth mAuth;
    private static final int SPLASH_DURATION = 2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();

        // Show splash screen then navigate
        new Handler().postDelayed(() -> {
            FirebaseUser currentUser = mAuth.getCurrentUser();
            if (currentUser != null) {
                // User already logged in
                startActivity(new Intent(MainActivity.this, HomeActivity.class));
            } else {
                // Navigate to login
                startActivity(new Intent(MainActivity.this, LoginActivity.class));
            }
            finish();
        }, SPLASH_DURATION);
    }
}
