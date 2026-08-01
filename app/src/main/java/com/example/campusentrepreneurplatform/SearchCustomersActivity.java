package com.example.campusentrepreneurplatform;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class SearchCustomersActivity extends AppCompatActivity {

    private EditText etSearchQuery;
    private Button btnSearch;
    private RecyclerView rvSearchResults;
    private CustomerAdapter adapter;
    private List<Customer> searchResults;
    private CustomerRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_customers);

        etSearchQuery = findViewById(R.id.etSearchQuery);
        btnSearch = findViewById(R.id.btnSearch);
        rvSearchResults = findViewById(R.id.rvSearchResults);
        rvSearchResults.setLayoutManager(new LinearLayoutManager(this));

        searchResults = new ArrayList<>();
        repository = new CustomerRepository();

        btnSearch.setOnClickListener(v -> performSearch());
    }

    private void performSearch() {
        String query = etSearchQuery.getText().toString().trim();
        if (query.isEmpty()) {
            Toast.makeText(this, "Enter a name to search", Toast.LENGTH_SHORT).show();
            return;
        }

        repository.searchCustomers(query)
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    searchResults.clear();
                    for (DocumentSnapshot document : queryDocumentSnapshots) {
                        Customer customer = document.toObject(Customer.class);
                        if (customer != null) {
                            customer.setId(document.getId());
                            searchResults.add(customer);
                        }
                    }
                    adapter = new CustomerAdapter(searchResults, customer -> {
                        Intent intent = new Intent(SearchCustomersActivity.this, CustomerProfileActivity.class);
                        intent.putExtra("customer", customer);
                        startActivity(intent);
                    });
                    rvSearchResults.setAdapter(adapter);
                    if (searchResults.isEmpty()) {
                        Toast.makeText(this, "No customers found", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Search failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}
