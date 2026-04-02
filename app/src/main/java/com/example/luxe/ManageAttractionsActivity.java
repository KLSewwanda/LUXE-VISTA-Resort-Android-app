package com.example.luxe;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import android.Manifest;
import android.content.pm.PackageManager;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.bumptech.glide.Glide;

public class ManageAttractionsActivity extends AppCompatActivity {

    private EditText etAttractionName, etAttractionDescription, etAttractionLocation;
    private Button btnAddAttraction, btnUpdateAttraction, btnDeleteAttraction, btnSelectImage;
    private ListView lvAttractions;
    private AttractionDatabaseHelper dbHelper;
    private ArrayList<String> attractionList;
    private ArrayAdapter<String> attractionAdapter;
    private int selectedAttractionId = -1; // Store the ID of the selected attraction for update or delete
    private ImageView ivAttractionImage;
    private Uri imageUri;

    private static final int IMAGE_PICK_CODE = 1000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_attractions);

        etAttractionName = findViewById(R.id.etAttractionName);
        etAttractionDescription = findViewById(R.id.etAttractionDescription);
        etAttractionLocation = findViewById(R.id.etAttractionLocation);
        btnAddAttraction = findViewById(R.id.btnAddAttraction);
        btnUpdateAttraction = findViewById(R.id.btnUpdateAttraction);
        btnDeleteAttraction = findViewById(R.id.btnDeleteAttraction);
        lvAttractions = findViewById(R.id.lvAttractions);
        ivAttractionImage = findViewById(R.id.ivAttractionImage);
        btnSelectImage = findViewById(R.id.btnSelectImage);

        checkAndRequestPermissions();

        dbHelper = new AttractionDatabaseHelper(this);
        attractionList = new ArrayList<>();

        // Load attractions into the ListView
        loadAttractions();

        btnSelectImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType("image/*");
            startActivityForResult(intent, IMAGE_PICK_CODE);
        });

        lvAttractions.setOnItemClickListener((parent, view, position, id) -> {
            String selectedAttraction = attractionList.get(position);
            String[] attractionDetails = selectedAttraction.split(" - ");
            if (attractionDetails.length >= 4) {
                String name = attractionDetails[0];
                String description = attractionDetails[1];
                String location = attractionDetails[2];
                String imagePath = attractionDetails[3];

                etAttractionName.setText(name);
                etAttractionDescription.setText(description);
                etAttractionLocation.setText(location);

                if (!imagePath.isEmpty()) {
                    Glide.with(this).load(Uri.parse(imagePath)).placeholder(R.drawable.img).into(ivAttractionImage);
                } else {
                    ivAttractionImage.setImageResource(R.drawable.img); // Default image
                }

                selectedAttractionId = position + 1; // Assume ID is list position + 1 for simplicity
            } else {
                Toast.makeText(this, "Incomplete data for the attraction.", Toast.LENGTH_SHORT).show();
            }
        });

        btnAddAttraction.setOnClickListener(v -> addAttraction());
        btnUpdateAttraction.setOnClickListener(v -> updateAttraction());
        btnDeleteAttraction.setOnClickListener(v -> deleteAttraction());
    }

    @SuppressLint("WrongConstant")
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && requestCode == IMAGE_PICK_CODE && data != null) {
            imageUri = data.getData();
            ivAttractionImage.setImageURI(imageUri);

            if (imageUri != null) {
                try {
                    getContentResolver().takePersistableUriPermission(imageUri, Intent.FLAG_GRANT_READ_URI_PERMISSION);
                } catch (SecurityException e) {
                    e.printStackTrace();
                    Toast.makeText(this, "Unable to persist permissions for the selected image.", Toast.LENGTH_SHORT).show();
                }
            }
        }
    }

    private void checkAndRequestPermissions() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 101);
            }
        }
    }

    private void loadAttractions() {
        attractionList.clear();
        Cursor cursor = dbHelper.getAllAttractions();
        while (cursor.moveToNext()) {
            String name = cursor.getString(cursor.getColumnIndex(AttractionDatabaseHelper.COLUMN_ATTRACTION_NAME));
            String des = cursor.getString(cursor.getColumnIndex(AttractionDatabaseHelper.COLUMN_ATTRACTION_DESCRIPTION));
            String location = cursor.getString(cursor.getColumnIndex(AttractionDatabaseHelper.COLUMN_ATTRACTION_LOCATION));
            String imagePath = cursor.getString(cursor.getColumnIndex(AttractionDatabaseHelper.COLUMN_ATTRACTION_IMAGE_PATH));

            attractionList.add(name + " - " + des + " - " + location + " - " + imagePath);
        }
        cursor.close();
        attractionAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, attractionList);
        lvAttractions.setAdapter(attractionAdapter);
    }

    private void addAttraction() {
        String name = etAttractionName.getText().toString().trim();
        String des = etAttractionDescription.getText().toString().trim();
        String location = etAttractionLocation.getText().toString().trim();

        if (name.isEmpty() || des.isEmpty() || location.isEmpty() || imageUri == null) {
            Toast.makeText(this, "Please fill all fields and select an image", Toast.LENGTH_SHORT).show();
            return;
        }

        String imagePath = imageUri.toString();

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(AttractionDatabaseHelper.COLUMN_ATTRACTION_NAME, name);
        values.put(AttractionDatabaseHelper.COLUMN_ATTRACTION_DESCRIPTION, des);
        values.put(AttractionDatabaseHelper.COLUMN_ATTRACTION_LOCATION, location);
        values.put(AttractionDatabaseHelper.COLUMN_ATTRACTION_IMAGE_PATH, imagePath);

        long result = db.insert(AttractionDatabaseHelper.TABLE_ATTRACTIONS, null, values);
        db.close();

        if (result != -1) {
            Toast.makeText(this, "Attraction added successfully!", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Error adding attraction", Toast.LENGTH_SHORT).show();
        }
        loadAttractions();
    }

    private void updateAttraction() {
        // Implementation here...
    }

    private void deleteAttraction() {
        // Implementation here...
    }
}
