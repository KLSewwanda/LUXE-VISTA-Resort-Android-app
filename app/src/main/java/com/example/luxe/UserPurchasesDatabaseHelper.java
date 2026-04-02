package com.example.luxe;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class UserPurchasesDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "luxe_db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_PURCHASES = "purchases";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_USER_EMAIL = "user_email";
    private static final String COLUMN_SERVICE_NAME = "service_name";
    private static final String COLUMN_PRICE = "price";
    private static final String COLUMN_DATE = "date";

    public UserPurchasesDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_PURCHASES_TABLE = "CREATE TABLE " + TABLE_PURCHASES + "("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_USER_EMAIL + " TEXT,"
                + COLUMN_SERVICE_NAME + " TEXT,"
                + COLUMN_PRICE + " REAL,"
                + COLUMN_DATE + " TEXT"
                + ")";
        db.execSQL(CREATE_PURCHASES_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PURCHASES);
        onCreate(db);
    }

    public void addPurchase(String userEmail, String serviceName, double price, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USER_EMAIL, userEmail);
        values.put(COLUMN_SERVICE_NAME, serviceName);
        values.put(COLUMN_PRICE, price);
        values.put(COLUMN_DATE, date);
        db.insert(TABLE_PURCHASES, null, values);
        db.close();
    }

    public List<Purchase> getUserPurchases(String userEmail) {
        List<Purchase> purchases = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String query = "SELECT * FROM " + TABLE_PURCHASES + " WHERE " + COLUMN_USER_EMAIL + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{userEmail});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndex(COLUMN_ID));
                String serviceName = cursor.getString(cursor.getColumnIndex(COLUMN_SERVICE_NAME));
                double price = cursor.getDouble(cursor.getColumnIndex(COLUMN_PRICE));
                String date = cursor.getString(cursor.getColumnIndex(COLUMN_DATE));
                purchases.add(new Purchase(id, userEmail, serviceName, price, date));
            } while (cursor.moveToNext());
            cursor.close();
        }
        db.close();
        return purchases;
    }
}
