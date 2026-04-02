package com.example.luxe;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class AdminServicesActivity extends AppCompatActivity {

    private EditText etServiceName, etDescription, etPrice;
    private Button btnAddService, btnUpdateService, btnDeleteService;
    private ListView lvServices;
    private ServiceDatabaseHelper dbHelper;
    private ServiceAdapter adapter;
    private List<Service> serviceList;
    private int selectedServiceId = -1; // To store the selected service's ID

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_services);

        // Initialize views
        etServiceName = findViewById(R.id.etServiceName);
        etDescription = findViewById(R.id.etDescription);
        etPrice = findViewById(R.id.etPrice);
        btnAddService = findViewById(R.id.btnAddService);
        btnUpdateService = findViewById(R.id.btnUpdateService);
        btnDeleteService = findViewById(R.id.btnDeleteService);
        lvServices = findViewById(R.id.lvServices);

        // Initialize database helper and load services
        dbHelper = new ServiceDatabaseHelper(this);
        loadServices();

        // Add button click listener
        btnAddService.setOnClickListener(v -> {
            String name = etServiceName.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();

            if (!name.isEmpty() && !description.isEmpty() && !priceStr.isEmpty()) {
                double price = Double.parseDouble(priceStr);
                Service service = new Service(name, description, price);
                dbHelper.addService(service);
                loadServices();  // Refresh the list
                Toast.makeText(this, "Service added", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            }
        });

        // Update button click listener
        btnUpdateService.setOnClickListener(v -> {
            if (selectedServiceId != -1) {
                String name = etServiceName.getText().toString().trim();
                String description = etDescription.getText().toString().trim();
                String priceStr = etPrice.getText().toString().trim();

                if (!name.isEmpty() && !description.isEmpty() && !priceStr.isEmpty()) {
                    double price = Double.parseDouble(priceStr);
                    Service service = new Service(selectedServiceId, name, description, price);
                    dbHelper.updateService(service);
                    loadServices();  // Refresh the list
                    Toast.makeText(this, "Service updated", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "No service selected", Toast.LENGTH_SHORT).show();
            }
        });

        // Delete button click listener
        btnDeleteService.setOnClickListener(v -> {
            if (selectedServiceId != -1) {
                dbHelper.deleteService(selectedServiceId);
                loadServices();  // Refresh the list
                Toast.makeText(this, "Service deleted", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "No service selected", Toast.LENGTH_SHORT).show();
            }
        });

        // Set up item click listener for the list view
        lvServices.setOnItemClickListener((parent, view, position, id) -> {
            Service selectedService = serviceList.get(position);
            selectedServiceId = selectedService.getId(); // Set the selected service ID
            etServiceName.setText(selectedService.getServiceName());
            etDescription.setText(selectedService.getDescription());
            etPrice.setText(String.valueOf(selectedService.getPrice()));
        });
    }

    // Method to load the services from the database
    private void loadServices() {
        serviceList = dbHelper.getAllServices();
        adapter = new ServiceAdapter(this, serviceList);
        lvServices.setAdapter(adapter);
    }
}
