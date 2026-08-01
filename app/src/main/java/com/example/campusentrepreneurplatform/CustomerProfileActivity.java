package com.example.campusentrepreneurplatform;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CustomerProfileActivity extends AppCompatActivity {

    private TextView tvName, tvEmail, tvPhone, tvAddress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_profile);

        tvName = findViewById(R.id.tvProfileName);
        tvEmail = findViewById(R.id.tvProfileEmail);
        tvPhone = findViewById(R.id.tvProfilePhone);
        tvAddress = findViewById(R.id.tvProfileAddress);

        Customer customer = (Customer) getIntent().getSerializableExtra("customer");

        if (customer != null) {
            tvName.setText(customer.getName());
            tvEmail.setText(customer.getEmail());
            tvPhone.setText(customer.getPhone());
            tvAddress.setText(customer.getAddress());
        }
    }
}
