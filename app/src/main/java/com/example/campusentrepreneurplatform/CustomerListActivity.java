package com.example.campusentrepreneurplatform;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class CustomerListActivity extends AppCompatActivity {

    private RecyclerView rvCustomers;
    private CustomerAdapter adapter;
    private List<Customer> customerList;
    private CustomerRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_list);

        rvCustomers = findViewById(R.id.rvCustomers);
        rvCustomers.setLayoutManager(new LinearLayoutManager(this));

        customerList = new ArrayList<>();
        repository = new CustomerRepository();

        loadCustomers();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadCustomers();
    }

    private void loadCustomers() {
        repository.getAllCustomers()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    customerList.clear();
                    for (DocumentSnapshot document : queryDocumentSnapshots) {
                        Customer customer = document.toObject(Customer.class);
                        if (customer != null) {
                            customer.setId(document.getId());
                            customerList.add(customer);
                        }
                    }
                    adapter = new CustomerAdapter(customerList, customer -> {
                        Intent intent = new Intent(CustomerListActivity.this, CustomerProfileActivity.class);
                        intent.putExtra("customer", customer);
                        startActivity(intent);
                    });
                    rvCustomers.setAdapter(adapter);
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Error loading customers: " + e.getMessage(), Toast.LENGTH_SHORT).show());
    }
}
