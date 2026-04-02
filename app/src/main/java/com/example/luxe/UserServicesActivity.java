package com.example.luxe;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class UserServicesActivity extends AppCompatActivity {

    private ListView lvServices;
    private ServiceDatabaseHelper serviceDbHelper;
    private UserPurchasesDatabaseHelper purchasesDbHelper;
    private List<Service> serviceList;
    private String userEmail;  // Will pass this from the login activity

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_services);

        lvServices = findViewById(R.id.lvServices);
        serviceDbHelper = new ServiceDatabaseHelper(this);
        purchasesDbHelper = new UserPurchasesDatabaseHelper(this);

        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        userEmail = sharedPreferences.getString("userEmail", "Guest");

        // Load services from the database
        loadServices();

        // Set the item click listener to allow users to purchase services
        lvServices.setOnItemClickListener((parent, view, position, id) -> {
            Service selectedService = serviceList.get(position);
            showConfirmationDialog(selectedService);
        });
    }

    private void loadServices() {
        serviceList = serviceDbHelper.getAllServices();
        ServiceAdapter adapter = new ServiceAdapter(this, serviceList);
        lvServices.setAdapter(adapter);
    }

    private void showConfirmationDialog(Service service) {
        // Create and show the confirmation dialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Confirm Purchase")
                .setMessage("Are you sure you want to purchase the service: " + service.getServiceName() + " for $" + service.getPrice() + "?")
                .setCancelable(false)
                .setPositiveButton("Confirm", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        // Proceed with the purchase if confirmed
                        makePurchase(service);
                    }
                })
                .setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        // Cancel the purchase if user chooses cancel
                        dialog.dismiss();
                    }
                });

        builder.create().show();
    }

    private void makePurchase(Service service) {
        String date = "2024-11-17";  // You can use the current date here
        purchasesDbHelper.addPurchase(userEmail, service.getServiceName(), service.getPrice(), date);
        Toast.makeText(this, "Purchase Successful!", Toast.LENGTH_SHORT).show();
    }
}
