package com.example.luxe;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.List;

public class AdminHome extends AppCompatActivity {

    private CardView manageusers, manageuser, logout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_home);

        manageusers = findViewById(R.id.cardManageProducts);
        manageusers.setOnClickListener(v -> {
            Intent intent = new Intent(AdminHome.this, AdminRoomManagementActivity.class);
            startActivity(intent);
        });

        manageuser = findViewById(R.id.cardManageUsers);
        manageuser.setOnClickListener(v -> {
            Intent intent = new Intent(AdminHome.this, AdminServicesActivity.class);
            startActivity(intent);
        });

        logout = findViewById(R.id.cardLogout);
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminHome.this, UserLoginActivity.class);
                startActivity(intent);
            }
        });

        logout = findViewById(R.id.cardManageUser);
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AdminHome.this, ManageAttractionsActivity.class);
                startActivity(intent);
            }
        });
    }
}
