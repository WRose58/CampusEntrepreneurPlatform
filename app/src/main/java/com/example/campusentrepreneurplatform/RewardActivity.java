package com.example.campusentrepreneurplatform;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RewardActivity extends AppCompatActivity {

    private RecyclerView rvRewards;
    private RewardAdapter adapter;
    private List<RewardModel> rewardList;
    private FirebaseFirestore db;
    private DocumentReference userLoyaltyRef;
    private long userPoints = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reward);

        rvRewards = findViewById(R.id.rvRewards);
        rvRewards.setLayoutManager(new LinearLayoutManager(this));

        db = FirebaseFirestore.getInstance();
        userLoyaltyRef = db.collection("loyalty").document("user123");

        fetchUserPoints();
        setupRewards();
    }

    private void fetchUserPoints() {
        userLoyaltyRef.addSnapshotListener((snapshot, e) -> {
            if (snapshot != null && snapshot.exists()) {
                userPoints = snapshot.getLong("points") != null ? snapshot.getLong("points") : 0;
            }
        });
    }

    private void setupRewards() {
        rewardList = new ArrayList<>();
        rewardList.add(new RewardModel("Campus Cafe Voucher", 500));
        rewardList.add(new RewardModel("Printing Credit", 200));
        rewardList.add(new RewardModel("Bookstore Discount", 1000));

        adapter = new RewardAdapter(rewardList, reward -> {
            if (userPoints >= reward.getPointsRequired()) {
                redeemReward(reward);
            } else {
                Toast.makeText(RewardActivity.this, "Not enough points!", Toast.LENGTH_SHORT).show();
            }
        });
        rvRewards.setAdapter(adapter);
    }

    private void redeemReward(RewardModel reward) {
        long newPoints = userPoints - reward.getPointsRequired();
        
        // Use a transaction or a batch for atomicity, but simple update for now
        userLoyaltyRef.update("points", newPoints).addOnSuccessListener(aVoid -> {
            // Create redemption record
            Map<String, Object> redemption = new HashMap<>();
            redemption.put("rewardName", reward.getName());
            redemption.put("pointsUsed", reward.getPointsRequired());
            redemption.put("timestamp", System.currentTimeMillis());
            redemption.put("userId", "user123");

            db.collection("redemptions").add(redemption)
                    .addOnSuccessListener(documentReference -> {
                        Toast.makeText(RewardActivity.this, "Redeemed: " + reward.getName(), Toast.LENGTH_SHORT).show();
                    });
        });
    }
}
