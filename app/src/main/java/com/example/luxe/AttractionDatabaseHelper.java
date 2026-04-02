package com.example.luxe;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AttractionDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "luxe_vista_resort";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_ATTRACTIONS = "attractions";
    public static final String COLUMN_ATTRACTION_ID = "attraction_id";
    public static final String COLUMN_ATTRACTION_NAME = "attraction_name";
    public static final String COLUMN_ATTRACTION_DESCRIPTION = "attraction_description";
    public static final String COLUMN_ATTRACTION_LOCATION = "attraction_location";
    public static final String COLUMN_ATTRACTION_IMAGE_PATH = "image_path";

    public AttractionDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_ATTRACTIONS_TABLE = "CREATE TABLE " + TABLE_ATTRACTIONS + "("
                + COLUMN_ATTRACTION_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_ATTRACTION_NAME + " TEXT,"
                + COLUMN_ATTRACTION_DESCRIPTION + " TEXT,"
                + COLUMN_ATTRACTION_LOCATION + " TEXT,"
                + COLUMN_ATTRACTION_IMAGE_PATH + " TEXT" + ")";
        db.execSQL(CREATE_ATTRACTIONS_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ATTRACTIONS);
        onCreate(db);
    }

    // Add new attraction
    public boolean addAttraction(String name, String description, String location) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ATTRACTION_NAME, name);
        values.put(COLUMN_ATTRACTION_DESCRIPTION, description);
        values.put(COLUMN_ATTRACTION_LOCATION, location);

        long result = db.insert(TABLE_ATTRACTIONS, null, values);
        db.close();
        return result != -1;
    }

    // Update attraction
    public boolean updateAttraction(int id, String name, String description, String location) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ATTRACTION_NAME, name);
        values.put(COLUMN_ATTRACTION_DESCRIPTION, description);
        values.put(COLUMN_ATTRACTION_LOCATION, location);

        int rowsAffected = db.update(TABLE_ATTRACTIONS, values, COLUMN_ATTRACTION_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rowsAffected > 0;
    }

    // Delete attraction
    public boolean deleteAttraction(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete(TABLE_ATTRACTIONS, COLUMN_ATTRACTION_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return rowsDeleted > 0;
    }

    // Get all attractions
    public Cursor getAllAttractions() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_ATTRACTIONS, null);
    }
}
