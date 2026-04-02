package com.example.luxe;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class ViewRoomsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private UserRoomAdapter adapter;
    private List<UserRoom> roomList;
    private RoomDatabaseHelper dbHelper;
    private String loggedInUserEmail;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_rooms);

        // Retrieve logged-in user email from intent
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        loggedInUserEmail = sharedPreferences.getString("userEmail", "Guest");

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new RoomDatabaseHelper(this);

        roomList = new ArrayList<>();
        loadRoomsFromDatabase();

        adapter = new UserRoomAdapter(this, roomList, room -> showBookingDialog(room));
        recyclerView.setAdapter(adapter);
    }

    private void loadRoomsFromDatabase() {
        List<Room> adminRooms = dbHelper.getAllRooms();
        for (Room adminRoom : adminRooms) {
            roomList.add(new UserRoom(
                    adminRoom.getName(),
                    adminRoom.getDescription(),
                    adminRoom.getPrice()
            ));
        }
    }

    private void showBookingDialog(UserRoom room) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_booking, null);

        EditText etNumPeople = dialogView.findViewById(R.id.etNumPeople);
        TextView tvStartDate = dialogView.findViewById(R.id.tvStartDate);
        TextView tvEndDate = dialogView.findViewById(R.id.tvEndDate);
        Button btnSelectStartDate = dialogView.findViewById(R.id.btnSelectStartDate);
        Button btnSelectEndDate = dialogView.findViewById(R.id.btnSelectEndDate);

        Calendar calendar = Calendar.getInstance();

        btnSelectStartDate.setOnClickListener(v -> {
            new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                String date = dayOfMonth + "/" + (month + 1) + "/" + year;
                tvStartDate.setText(date);
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnSelectEndDate.setOnClickListener(v -> {
            new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                String date = dayOfMonth + "/" + (month + 1) + "/" + year;
                tvEndDate.setText(date);
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
        });

        builder.setView(dialogView)
                .setTitle("Book Room: " + room.getName())
                .setPositiveButton("Confirm", (dialog, which) -> {
                    String numPeople = etNumPeople.getText().toString();
                    String startDate = tvStartDate.getText().toString();
                    String endDate = tvEndDate.getText().toString();

                    if (numPeople.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
                        Toast.makeText(this, "Please fill all details.", Toast.LENGTH_SHORT).show();
                    } else {
                        confirmBooking(room, Integer.parseInt(numPeople), startDate, endDate);
                    }
                })
                .setNegativeButton("Cancel", null)
                .create()
                .show();
    }

    private void confirmBooking(UserRoom room, int numPeople, String startDate, String endDate) {
        // Save booking to database
        UserBookingsDatabaseHelper bookingsDbHelper = new UserBookingsDatabaseHelper(this);
        boolean success = bookingsDbHelper.addBooking(
                new UserBooking(room.getName(), numPeople, startDate, endDate, loggedInUserEmail)
        );
        if (success) {
            Toast.makeText(this, "Booking Confirmed!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Booking Failed. Try again.", Toast.LENGTH_SHORT).show();
        }
    }
}
