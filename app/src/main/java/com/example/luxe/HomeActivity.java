package com.example.luxe;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private ImageSliderAdapter adapter;
    private Handler sliderHandler = new Handler();
    private Runnable sliderRunnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Shared preferences to retrieve user data (if needed)
        SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
        String userEmail = sharedPreferences.getString("userEmail", "Guest");

        // Set up the image slider
        viewPager = findViewById(R.id.viewPager);
        List<Integer> imageList = new ArrayList<>();
        imageList.add(R.drawable.img_1);
        imageList.add(R.drawable.img_2);
        imageList.add(R.drawable.img_3);
        imageList.add(R.drawable.img_4);
        imageList.add(R.drawable.img_5);

        // Set up adapter
        adapter = new ImageSliderAdapter(this, imageList);
        viewPager.setAdapter(adapter);

        // Set up auto-scroll functionality
        setupAutoScroll();
    }

    private void setupAutoScroll() {
        sliderRunnable = new Runnable() {
            @Override
            public void run() {
                int currentItem = viewPager.getCurrentItem();
                int nextItem = (currentItem + 1) % adapter.getItemCount(); // Loop back to the start
                viewPager.setCurrentItem(nextItem, true); // Smooth scrolling
                sliderHandler.postDelayed(this, 3000); // Delay of 3 seconds
            }
        };

        sliderHandler.postDelayed(sliderRunnable, 3000); // Start the auto-scroll after 3 seconds

        // Stop auto-scroll when the user interacts manually
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                sliderHandler.removeCallbacks(sliderRunnable); // Stop the previous auto-scroll
                sliderHandler.postDelayed(sliderRunnable, 3000); // Restart auto-scroll after 3 seconds of delay
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        sliderHandler.removeCallbacks(sliderRunnable); // Clean up the handler when the activity is destroyed
    }

    // Navigation methods (unchanged)
    public void openRoomBooking(View view) {
        startActivity(new Intent(this, ViewRoomsActivity.class));
    }

    public void openServiceReservation(View view) {
        startActivity(new Intent(this, UserServicesActivity.class));
    }

    public void openProfile(View view) {
        startActivity(new Intent(this, UserProfileActivity.class));
    }

    public void openNearbyAttractions(View view) {
        startActivity(new Intent(this, UserAttractionsActivity.class));
    }

    public void openRoomBookings(View view) {
        startActivity(new Intent(this, UserBookingsActivity.class));
    }

    public void openBooking(View view) {
        startActivity(new Intent(this, UserPurchasesActivity.class));
    }

    public void openFAQ(View view) {
        Intent intent = new Intent(this, FAQActivity.class); // Navigate to FAQActivity
        startActivity(intent);
    }
    public void openAboutUs(View view) {
        startActivity(new Intent(this, AboutUsActivity.class));
    }

}
