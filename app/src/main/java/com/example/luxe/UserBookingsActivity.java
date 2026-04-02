package com.example.luxe;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class UserBookingsActivity extends AppCompatActivity {
    private RecyclerView rvUserBookings;
    private TextView tvNoBookings;
    private UserBookingsDatabaseHelper dbHelper;
    private UserBookingsAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_bookings);

        rvUserBookings = findViewById(R.id.rvUserBookings);
        tvNoBookings = findViewById(R.id.tvNoBookings);

        dbHelper = new UserBookingsDatabaseHelper(this);

        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String loggedInUserEmail = sharedPreferences.getString("userEmail", "Guest");
        List<UserBooking> bookings = dbHelper.getUserBookings(loggedInUserEmail);

        if (bookings.isEmpty()) {
            tvNoBookings.setVisibility(View.VISIBLE);
            rvUserBookings.setVisibility(View.GONE);
        } else {
            tvNoBookings.setVisibility(View.GONE);
            rvUserBookings.setVisibility(View.VISIBLE);

            adapter = new UserBookingsAdapter(this, bookings, booking -> {
                if (dbHelper.cancelBooking(booking.getId())) {
                    Toast.makeText(this, "Booking cancelled successfully", Toast.LENGTH_SHORT).show();
                    bookings.remove(booking);
                    adapter.notifyDataSetChanged();
                    if (bookings.isEmpty()) {
                        tvNoBookings.setVisibility(View.VISIBLE);
                    }
                } else {
                    Toast.makeText(this, "Failed to cancel booking", Toast.LENGTH_SHORT).show();
                }
            });

            rvUserBookings.setLayoutManager(new LinearLayoutManager(this));
            rvUserBookings.setAdapter(adapter);
        }
    }
}
