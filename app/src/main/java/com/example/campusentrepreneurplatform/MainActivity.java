package com.example.campusentrepreneurplatform;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {
    DatabaseReference database;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mAuth = FirebaseAuth.getInstance();

        // Check if user is logged in
        if (mAuth.getCurrentUser() == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        findViewById(R.id.btnGoToRegister).setOnClickListener(v -> 
            startActivity(new Intent(this, CustomerRegistrationActivity.class))
        );

        findViewById(R.id.btnGoToList).setOnClickListener(v -> 
            startActivity(new Intent(this, CustomerListActivity.class))
        );

        findViewById(R.id.btnGoToSearch).setOnClickListener(v -> 
            startActivity(new Intent(this, SearchCustomersActivity.class))
        );

        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            mAuth.signOut();
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        database = FirebaseDatabase.getInstance("https://campusentrepreneurplatform-default-rtdb.firebaseio.com/").getReference();

    }
}
