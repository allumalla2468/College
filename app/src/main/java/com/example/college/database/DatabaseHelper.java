package com.example.college.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.college.model.User;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "User.db";
    private static final int DATABASE_VERSION = 1;

    // Table name and column names
    public static final String TABLE_NAME = "users";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_USERNAME = "username";
    public static final String COLUMN_EMAIL = "email";
    public static final String COLUMN_PASSWORD = "password";
    public static final String COLUMN_PHONE = "phone";
    public static final String COLUMN_AGE = "age";
    public static final String COLUMN_ADDRESS = "address";

    // Create table query
    private static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_USERNAME + " TEXT, " +
                    COLUMN_EMAIL + " TEXT, " +
                    COLUMN_PASSWORD + " TEXT, " +
                    COLUMN_PHONE + " TEXT, " +
                    COLUMN_AGE + " TEXT, " +
                    COLUMN_ADDRESS + " TEXT)";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Method to insert a new user into the database
    public long insertUser(String username, String  email, String password, String phone, String age, String address) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_PHONE, phone);
        values.put(COLUMN_AGE, age);
        values.put(COLUMN_ADDRESS, address);
        long result = db.insert(TABLE_NAME, null, values);
        db.close();
        return result;
    }


    public boolean deleteUser(String username) {
        SQLiteDatabase db = this.getWritableDatabase();
        String whereClause = COLUMN_USERNAME + "=?";
        String[] whereArgs = {username};
        int rowsDeleted = db.delete(TABLE_NAME, whereClause, whereArgs);
        db.close();
        return rowsDeleted > 0;
    }


    public boolean updateUser(String username, String email, String password, String phone, String age, String address) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_EMAIL, email);
        values.put(COLUMN_PASSWORD, password);
        values.put(COLUMN_PHONE, phone);
        values.put(COLUMN_AGE, age);
        values.put(COLUMN_ADDRESS, address);

        // Define the WHERE clause to update the user based on their username
        String whereClause = COLUMN_USERNAME + " = ?";
        String[] whereArgs = {username};

        // Perform the update operation
        int rowsAffected = db.update(TABLE_NAME, values, whereClause, whereArgs);

        // Close the database connection
        db.close();

        // Check if the update operation was successful
        return rowsAffected > 0;
    }


    // Method to authenticate a user based on username and password
    public boolean authenticateUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ID};
        String selection = COLUMN_USERNAME + "=? AND " + COLUMN_PASSWORD + "=?";
        String[] selectionArgs = {username, password};
        Cursor cursor = db.query(TABLE_NAME, columns, selection, selectionArgs, null, null, null);
        int count = cursor.getCount();
        cursor.close();
        db.close();
        return count > 0;
    }


    // Method to fetch user details by username from the database
    public User getUserByUsername(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        User user = null;
        String[] columns = {COLUMN_EMAIL, COLUMN_PHONE, COLUMN_AGE, COLUMN_ADDRESS};
        String selection = COLUMN_USERNAME + "=?";
        String[] selectionArgs = {username};
        Cursor cursor = db.query(TABLE_NAME, columns, selection, selectionArgs, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            int emailIndex = cursor.getColumnIndex(COLUMN_EMAIL);
            int phoneIndex = cursor.getColumnIndex(COLUMN_PHONE);
            int ageIndex = cursor.getColumnIndex(COLUMN_AGE);
            int addressIndex = cursor.getColumnIndex(COLUMN_ADDRESS);

            if (emailIndex != -1 && phoneIndex != -1 && ageIndex != -1 && addressIndex != -1) {
                String email = cursor.getString(emailIndex);
                String phone = cursor.getString(phoneIndex);
                String age = cursor.getString(ageIndex);
                String address = cursor.getString(addressIndex);
                user = new User(username, email, phone, age, address);
            } else {
                // Handle the case where one or more columns are missing
                // Log an error or throw an exception as needed
            }
            cursor.close();
        }
        db.close();
        return user;
    }



    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }

    public Cursor getAllUsernames() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_NAME, new String[]{COLUMN_USERNAME}, null, null, null, null, null);
    }


}

