
package com.example.campusemergencyalert;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "CampusSafety.db";
    private static final int DB_VERSION = 2;

    public DatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // Emergency Alerts Table
        db.execSQL("CREATE TABLE alerts (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "type TEXT, " +
                "description TEXT, " +
                "date TEXT, " +
                "latitude REAL, " +
                "longitude REAL)");

        // Emergency Contacts Table
        db.execSQL("CREATE TABLE contacts (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "phone TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion, int newVersion) {

        if (oldVersion < 2) {
            db.execSQL(
                    "ALTER TABLE alerts ADD COLUMN latitude REAL"
            );

            db.execSQL(
                    "ALTER TABLE alerts ADD COLUMN longitude REAL"
            );
        }
    }

    // Save Emergency Alert Without Location
    public boolean insertAlert(String type,
                               String description,
                               String date) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("type", type);
        values.put("description", description);
        values.put("date", date);

        long result = db.insert("alerts", null, values);

        return result != -1;
    }

    // Save Emergency Alert With GPS Location
    public boolean insertAlertWithLocation(
            String type,
            String description,
            String date,
            double latitude,
            double longitude) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("type", type);
        values.put("description", description);
        values.put("date", date);
        values.put("latitude", latitude);
        values.put("longitude", longitude);

        long result = db.insert("alerts", null, values);

        return result != -1;
    }

    // Get All Emergency Alerts
    public Cursor getAllAlerts() {

        SQLiteDatabase db = getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM alerts ORDER BY id DESC",
                null
        );
    }

    // Save Emergency Contact
    public boolean insertContact(String name, String phone) {

        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("phone", phone);

        long result = db.insert("contacts", null, values);

        return result != -1;
    }

    // Get All Emergency Contacts
    public Cursor getAllContacts() {

        SQLiteDatabase db = getReadableDatabase();

        return db.rawQuery(
                "SELECT * FROM contacts ORDER BY id DESC",
                null
        );
    }
}
