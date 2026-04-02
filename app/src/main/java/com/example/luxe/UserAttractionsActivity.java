package com.example.luxe;

import android.database.Cursor;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class UserAttractionsActivity extends AppCompatActivity {

    private RecyclerView rvAttractions;
    private UserAttractionAdapter adapter;
    private List<UserAttraction> attractions;
    private AttractionDatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_attractions);

        rvAttractions = findViewById(R.id.rvAttractions);
        rvAttractions.setLayoutManager(new LinearLayoutManager(this));

        attractions = new ArrayList<>();
        dbHelper = new AttractionDatabaseHelper(this);

        // Load attractions from the database
        loadAttractions();

        adapter = new UserAttractionAdapter(this, attractions);
        rvAttractions.setAdapter(adapter);
    }

    private void loadAttractions() {
        Cursor cursor = dbHelper.getAllAttractions();
        while (cursor.moveToNext()) {
            String name = cursor.getString(cursor.getColumnIndex(AttractionDatabaseHelper.COLUMN_ATTRACTION_NAME));
            String description = cursor.getString(cursor.getColumnIndex(AttractionDatabaseHelper.COLUMN_ATTRACTION_DESCRIPTION));
            String imagePath = cursor.getString(cursor.getColumnIndex(AttractionDatabaseHelper.COLUMN_ATTRACTION_IMAGE_PATH));
            String location = cursor.getString(cursor.getColumnIndex(AttractionDatabaseHelper.COLUMN_ATTRACTION_LOCATION));

            attractions.add(new UserAttraction(name, description, imagePath, location));
        }
        cursor.close();
    }
}
