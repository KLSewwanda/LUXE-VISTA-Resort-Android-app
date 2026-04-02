package com.example.luxe;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class UserPurchasesActivity extends AppCompatActivity {

    private ListView lvPurchases;
    private UserPurchasesDatabaseHelper purchasesDbHelper;
    private String userEmail;  // User email passed from previous activity

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_purchases);

        lvPurchases = findViewById(R.id.lvPurchases);
        purchasesDbHelper = new UserPurchasesDatabaseHelper(this);

        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        userEmail = sharedPreferences.getString("userEmail", "Guest");

        // Load the user's purchase history
        loadPurchases();
    }

    private void loadPurchases() {
        List<Purchase> purchaseList = purchasesDbHelper.getUserPurchases(userEmail);
        if (purchaseList.isEmpty()) {
            Toast.makeText(this, "No purchases found", Toast.LENGTH_SHORT).show();
        } else {
            PurchaseAdapter adapter = new PurchaseAdapter(this, purchaseList);
            lvPurchases.setAdapter(adapter);
        }
    }
}
