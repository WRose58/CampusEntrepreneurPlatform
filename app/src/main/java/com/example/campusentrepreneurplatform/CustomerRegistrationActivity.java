package com.example.campusentrepreneurplatform;

import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CustomerRegistrationActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPhone, etAddress;
    private CustomerRepository repository;
    private Customer existingCustomer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_registration);

        repository = new CustomerRepository();

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etAddress = findViewById(R.id.etAddress);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvTitle = findViewById(R.id.tvRegistrationTitle);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            existingCustomer = getIntent().getSerializableExtra("customer", Customer.class);
        } else {
            existingCustomer = (Customer) getSerializableDeprecated();
        }

        if (existingCustomer != null) {
            tvTitle.setText("Edit Customer");
            etName.setText(existingCustomer.getName());
            etEmail.setText(existingCustomer.getEmail());
            etPhone.setText(existingCustomer.getPhone());
            etAddress.setText(existingCustomer.getAddress());
            btnRegister.setText("Update Customer");
        }

        btnRegister.setOnClickListener(v -> registerCustomer());
    }

    @SuppressWarnings("deprecation")
    private java.io.Serializable getSerializableDeprecated() {
        return getIntent().getSerializableExtra("customer");
    }

    private void registerCustomer() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String address = etAddress.getText().toString().trim();

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(CustomerRegistrationActivity.this, "Please fill in required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (existingCustomer == null) {
            Customer customer = new Customer(null, name, email, phone, address);
            repository.addCustomer(customer)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(CustomerRegistrationActivity.this, "Customer added successfully", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> Toast.makeText(CustomerRegistrationActivity.this, "Error adding customer: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        } else {
            existingCustomer.setName(name);
            existingCustomer.setEmail(email);
            existingCustomer.setPhone(phone);
            existingCustomer.setAddress(address);
            repository.updateCustomer(existingCustomer)
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(CustomerRegistrationActivity.this, "Customer updated successfully", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e -> Toast.makeText(CustomerRegistrationActivity.this, "Error updating customer: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        }
    }
}
