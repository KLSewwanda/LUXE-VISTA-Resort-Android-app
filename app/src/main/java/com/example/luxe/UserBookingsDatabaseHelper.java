package com.example.luxe;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class UserBookingsDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "LuxeBookings.db";
    private static final int DATABASE_VERSION = 2; // Incremented version

    private static final String TABLE_BOOKINGS = "bookings";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_ROOM_NAME = "room_name";
    private static final String COLUMN_NUM_PEOPLE = "num_people";
    private static final String COLUMN_START_DATE = "start_date";
    private static final String COLUMN_END_DATE = "end_date";
    private static final String COLUMN_USER_EMAIL = "user_email"; // New column

    public UserBookingsDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_BOOKINGS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_ROOM_NAME + " TEXT, " +
                COLUMN_NUM_PEOPLE + " INTEGER, " +
                COLUMN_START_DATE + " TEXT, " +
                COLUMN_END_DATE + " TEXT, " +
                COLUMN_USER_EMAIL + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            db.execSQL("ALTER TABLE " + TABLE_BOOKINGS + " ADD COLUMN " + COLUMN_USER_EMAIL + " TEXT");
        }
    }

    public boolean addBooking(UserBooking booking) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ROOM_NAME, booking.getRoomName());
        values.put(COLUMN_NUM_PEOPLE, booking.getNumPeople());
        values.put(COLUMN_START_DATE, booking.getStartDate());
        values.put(COLUMN_END_DATE, booking.getEndDate());
        values.put(COLUMN_USER_EMAIL, booking.getUserEmail());

        long result = db.insert(TABLE_BOOKINGS, null, values);
        db.close();
        return result != -1;
    }

    public List<UserBooking> getUserBookings(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();
        List<UserBooking> bookings = new ArrayList<>();
        Cursor cursor = db.query(
                TABLE_BOOKINGS,
                null,
                COLUMN_USER_EMAIL + " = ?",
                new String[]{userEmail},
                null,
                null,
                COLUMN_START_DATE + " ASC"
        );

        if (cursor.moveToFirst()) {
            do {
                bookings.add(new UserBooking(
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ROOM_NAME)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_NUM_PEOPLE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_START_DATE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_END_DATE)),
                        cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_EMAIL))
                ));
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();
        return bookings;
    }

    public boolean cancelBooking(int bookingId) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rowsDeleted = db.delete(TABLE_BOOKINGS, COLUMN_ID + " = ?", new String[]{String.valueOf(bookingId)});
        db.close();
        return rowsDeleted > 0;
    }


}
