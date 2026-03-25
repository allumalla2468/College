package com.example.college;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.example.college.database.DatabaseHelper;
import com.example.college.databinding.ActivityHomeBinding;
import com.example.college.model.User;

public class Home extends AppCompatActivity {

    DatabaseHelper dbHelper;
    ActivityHomeBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);

        // Get the username of the logged-in user passed from the LoginActivity
        String loggedInUsername = getIntent().getStringExtra("username");

        binding.backBtn.setOnClickListener(v -> {
            finish();
        });

        // Fetch user details from SQLite database
        User user = dbHelper.getUserByUsername(loggedInUsername);

        if (user != null) {
            // Display user details on the home page
            binding.lusername.setText(loggedInUsername);
            binding.lemail.setText(user.getEmail());
            binding.lphone.setText(user.getPhone());
            binding.lage.setText(user.getAge());
            binding.laddress.setText(user.getAddress());
        } else {
            // If user details are not found, display an error message
            Toast.makeText(this, "User details not found", Toast.LENGTH_SHORT).show();
        }
    }
}
