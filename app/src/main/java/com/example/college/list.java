package com.example.college;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.college.database.DatabaseHelper;
import com.example.college.databinding.ActivityListBinding;

import java.util.ArrayList;
import java.util.List;

public class list extends AppCompatActivity {

    RecyclerView userRecyclerView;
    DatabaseHelper dbHelper;
    UserListAdapter adapter;

    ActivityListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        userRecyclerView = findViewById(R.id.userRecyclerView);
        dbHelper = new DatabaseHelper(this);

        List<String> userList = fetchAllUsernames();

        // Set up RecyclerView with LinearLayoutManager
        userRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Initialize and set the adapter
        adapter = new UserListAdapter(this, userList);
        userRecyclerView.setAdapter(adapter);

        // Set click listener for RecyclerView items
        adapter.setOnItemClickListener((position, username) -> {
            // Start the UserDetailsActivity to display full details of the selected user
            Intent intent = new Intent(list.this, Home.class);
            intent.putExtra("username", username);
            startActivity(intent);
        });
    }

    // Method to fetch all usernames from SQLite database
    private List<String> fetchAllUsernames() {
        List<String> userList = new ArrayList<>();

        // Fetch all usernames from SQLite database
        Cursor cursor = dbHelper.getAllUsernames();
        if (cursor != null && cursor.moveToFirst()) {
            do {
                String username = cursor.getString(cursor.getColumnIndex(DatabaseHelper.COLUMN_USERNAME));
                userList.add(username);
            } while (cursor.moveToNext());
            cursor.close();
        }

        return userList;
    }
}
