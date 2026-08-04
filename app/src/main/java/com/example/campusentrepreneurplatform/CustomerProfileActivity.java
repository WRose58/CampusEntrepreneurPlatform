package com.example.campusentrepreneurplatform;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class CustomerProfileActivity extends AppCompatActivity {

    private TextView tvName, tvEmail, tvPhone, tvAddress;
    private Customer customer;
    private CustomerRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_profile);

        repository = new CustomerRepository();

        tvName = findViewById(R.id.tvProfileName);
        tvEmail = findViewById(R.id.tvProfileEmail);
        tvPhone = findViewById(R.id.tvProfilePhone);
        tvAddress = findViewById(R.id.tvProfileAddress);
        Button btnEdit = findViewById(R.id.btnEditCustomer);
        Button btnDelete = findViewById(R.id.btnDeleteCustomer);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            customer = getIntent().getSerializableExtra("customer", Customer.class);
        } else {
            customer = (Customer) getSerializableDeprecated();
        }

        if (customer != null) {
            displayCustomer();
        }

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(this, CustomerRegistrationActivity.class);
            intent.putExtra("customer", customer);
            startActivity(intent);
        });

        btnDelete.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Delete Customer")
                .setMessage("Are you sure you want to delete this customer?")
                .setPositiveButton("Yes", (dialog, which) -> deleteCustomer())
                .setNegativeButton("No", null)
                .show());
    }

    @SuppressWarnings("deprecation")
    private java.io.Serializable getSerializableDeprecated() {
        return getIntent().getSerializableExtra("customer");
    }

    private void displayCustomer() {
        tvName.setText(customer.getName());
        tvEmail.setText(customer.getEmail());
        tvPhone.setText(customer.getPhone());
        tvAddress.setText(customer.getAddress());
    }

    private void deleteCustomer() {
        repository.deleteCustomer(customer.getId())
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Customer deleted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Error deleting: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (customer != null && customer.getId() != null) {
            repository.getCustomerById(customer.getId())
                    .addOnSuccessListener(documentSnapshot -> {
                        Customer updated = documentSnapshot.toObject(Customer.class);
                        if (updated != null) {
                            updated.setId(documentSnapshot.getId());
                            this.customer = updated;
                            displayCustomer();
                        }
                    });
        }
    }
}
