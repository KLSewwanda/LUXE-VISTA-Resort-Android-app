package com.example.luxe;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class UserProfileActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnUpdateProfile, btnDeleteAccount;
    private UserDatabaseHelper dbHelper;
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Initialize UI elements
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile);
        btnDeleteAccount = findViewById(R.id.btnDeleteAccount);

        // Initialize database helper
        dbHelper = new UserDatabaseHelper(this);

        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        userEmail = sharedPreferences.getString("userEmail", "Guest");

        // Load user profile information
        loadUserProfile();

        // Handle update profile button click
        btnUpdateProfile.setOnClickListener(v -> updateProfile());

        // Handle delete account button click
        btnDeleteAccount.setOnClickListener(v -> confirmDeleteAccount());
    }

    private void loadUserProfile() {
        // For now, only displaying email (you can expand with more user details)
        etEmail.setText(userEmail);
    }

    private void updateProfile() {
        String newPassword = etPassword.getText().toString().trim();

        if (newPassword.isEmpty()) {
            Toast.makeText(this, "Password cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        // Update the password in the database
        boolean isUpdated = dbHelper.updateUserPassword(userEmail, newPassword);

        if (isUpdated) {
            Toast.makeText(this, "Profile updated successfully", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Failed to update profile", Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmDeleteAccount() {
        // Show a confirmation dialog before deleting the account
        new AlertDialog.Builder(this)
                .setTitle("Delete Account")
                .setMessage("Are you sure you want to delete your account? This action cannot be undone.")
                .setPositiveButton("Delete", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        deleteAccount();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void deleteAccount() {
        // Delete user account from the database
        boolean isDeleted = dbHelper.deleteUser(userEmail);

        if (isDeleted) {
            Toast.makeText(this, "Account deleted successfully", Toast.LENGTH_SHORT).show();
            finish();  // Close the activity and return to login screen
        } else {
            Toast.makeText(this, "Failed to delete account", Toast.LENGTH_SHORT).show();
        }
    }
}
