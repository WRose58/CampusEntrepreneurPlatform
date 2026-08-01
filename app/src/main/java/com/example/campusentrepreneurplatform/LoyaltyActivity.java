package com.example.campusentrepreneurplatform;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class LoyaltyActivity extends AppCompatActivity {

    private TextView tvPoints;
    private Button btnViewRewards, btnAwardPoints;
    private FirebaseFirestore db;
    private DocumentReference userLoyaltyRef;
    private long currentPoints = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loyalty);

        tvPoints = findViewById(R.id.tvPoints);
        btnViewRewards = findViewById(R.id.btnViewRewards);
        btnAwardPoints = findViewById(R.id.btnAwardPoints);

        db = FirebaseFirestore.getInstance();
        // For testing purposes as per instructions, using "user123"
        userLoyaltyRef = db.collection("loyalty").document("user123");

        listenToLoyaltyPoints();

        btnViewRewards.setOnClickListener(v -> {
            Intent intent = new Intent(LoyaltyActivity.this, RewardActivity.class);
            startActivity(intent);
        });

        btnAwardPoints.setOnClickListener(v -> {
            // Simulate earning points: add 100 points
            userLoyaltyRef.update("points", currentPoints + 100)
                    .addOnSuccessListener(aVoid -> Toast.makeText(LoyaltyActivity.this, "Points Awarded!", Toast.LENGTH_SHORT).show())
                    .addOnFailureListener(e -> Toast.makeText(LoyaltyActivity.this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        });
    }

    private void listenToLoyaltyPoints() {
        userLoyaltyRef.addSnapshotListener((snapshot, e) -> {
            if (e != null) {
                Toast.makeText(LoyaltyActivity.this, "Listen failed.", Toast.LENGTH_SHORT).show();
                return;
            }

            if (snapshot != null && snapshot.exists()) {
                currentPoints = snapshot.getLong("points") != null ? snapshot.getLong("points") : 0;
                tvPoints.setText(String.valueOf(currentPoints));
            } else {
                // If it doesn't exist, create it with 2500 points as per test initial state
                userLoyaltyRef.set(new LoyaltyModel(2500));
            }
        });
    }
}
