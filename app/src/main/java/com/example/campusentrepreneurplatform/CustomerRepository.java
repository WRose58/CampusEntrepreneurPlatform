package com.example.campusentrepreneurplatform;

import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QuerySnapshot;

public class CustomerRepository {
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private final CollectionReference customersRef = db.collection("customers");

    public Task<DocumentReference> addCustomer(Customer customer) {
        return customersRef.add(customer);
    }

    public Task<QuerySnapshot> getAllCustomers() {
        return customersRef.get();
    }

    public Task<QuerySnapshot> searchCustomers(String query) {
        return customersRef.whereGreaterThanOrEqualTo("name", query)
                .whereLessThanOrEqualTo("name", query + "\uf8ff")
                .get();
    }

    public Task<Void> updateCustomer(Customer customer) {
        return customersRef.document(customer.getId()).set(customer);
    }

    public Task<Void> deleteCustomer(String customerId) {
        return customersRef.document(customerId).delete();
    }
}
