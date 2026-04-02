package com.example.luxe;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class ServiceDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "LuxeServices.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_SERVICES = "services";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_SERVICE_NAME = "service_name";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_PRICE = "price";

    public ServiceDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_SERVICES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_SERVICE_NAME + " TEXT, " +
                COLUMN_DESCRIPTION + " TEXT, " +
                COLUMN_PRICE + " REAL)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICES);
        onCreate(db);
    }

    public boolean addService(Service service) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SERVICE_NAME, service.getServiceName());
        values.put(COLUMN_DESCRIPTION, service.getDescription());
        values.put(COLUMN_PRICE, service.getPrice());

        long result = db.insert(TABLE_SERVICES, null, values);
        db.close();
        return result != -1;
    }

    public boolean updateService(Service service) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SERVICE_NAME, service.getServiceName());
        values.put(COLUMN_DESCRIPTION, service.getDescription());
        values.put(COLUMN_PRICE, service.getPrice());

        int result = db.update(TABLE_SERVICES, values, COLUMN_ID + " = ?", new String[]{String.valueOf(service.getId())});
        db.close();
        return result > 0;
    }

    public boolean deleteService(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_SERVICES, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return result > 0;
    }

    public List<Service> getAllServices() {
        List<Service> serviceList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_SERVICES, null);

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndex(COLUMN_ID));
                String serviceName = cursor.getString(cursor.getColumnIndex(COLUMN_SERVICE_NAME));
                String description = cursor.getString(cursor.getColumnIndex(COLUMN_DESCRIPTION));
                double price = cursor.getDouble(cursor.getColumnIndex(COLUMN_PRICE));

                serviceList.add(new Service(id, serviceName, description, price));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return serviceList;
    }
}
