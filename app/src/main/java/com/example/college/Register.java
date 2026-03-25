package com.example.college;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

import com.example.college.database.DatabaseHelper;
import com.example.college.databinding.ActivityRegisterBinding;
import com.example.college.model.User;

public class Register extends AppCompatActivity {

    private static final String TAG = "RegisterActivity";

    ActivityRegisterBinding binding;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);

        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("username")) {
            String existingUsername = intent.getStringExtra("username");
            User existingUser = dbHelper.getUserByUsername(existingUsername);
            if (existingUser != null) {
                binding.registerBtn.setText("Edit");
                binding.text.setVisibility(View.GONE);
                binding.passId.setVisibility(View.GONE);
                // Populate EditText fields with the existing user details
                binding.username.setText(existingUser.getUsername());
                binding.email.setText(existingUser.getEmail());
                binding.phone.setText(existingUser.getPhone());
                binding.age.setText(existingUser.getAge());
                binding.address.setText(existingUser.getAddress());
            }
        }

        binding.registerBtn.setOnClickListener(view -> {
            String usernameValue = binding.username.getText().toString();
            String emailValue = binding.email.getText().toString();
            String passwordValue = binding.password.getText().toString();
            String phoneValue = binding.phone.getText().toString();
            String ageValue = binding.age.getText().toString();
            String addressValue = binding.address.getText().toString();


            if (TextUtils.isEmpty(usernameValue) || TextUtils.isEmpty(emailValue) ||
                    TextUtils.isEmpty(phoneValue) ||
                    TextUtils.isEmpty(ageValue) || TextUtils.isEmpty(addressValue)) {
                Toast.makeText(Register.this, "Please enter all details", Toast.LENGTH_SHORT).show();
                return;
            }

            if (binding.registerBtn.getText().toString().equals("Edit")) {
                // If in edit mode, update user directly
                boolean updated = dbHelper.updateUser(usernameValue, emailValue, passwordValue, phoneValue, ageValue, addressValue);
                if (updated) {
                    Log.d(TAG, "User details updated successfully!");
                    Toast.makeText(Register.this, "User details updated!", Toast.LENGTH_SHORT).show();
                } else {
                    Log.e(TAG, "Error updating user details");
                    Toast.makeText(Register.this, "Error updating user details", Toast.LENGTH_SHORT).show();
                }

            } else {
                // If in registration mode, check for username uniqueness
                User existingUser = dbHelper.getUserByUsername(usernameValue);
                if (existingUser != null) {
                    Toast.makeText(Register.this, "Username already exists. Please choose a different username.", Toast.LENGTH_SHORT).show();
                    return;
                }

                long result = dbHelper.insertUser(usernameValue, emailValue, passwordValue, phoneValue, ageValue, addressValue);
                if (result != -1) {
                    Log.d(TAG, "New user registered successfully!");
                    Toast.makeText(Register.this, "New user registered!", Toast.LENGTH_SHORT).show();
                } else {
                    Log.e(TAG, "Error registering new user");
                    Toast.makeText(Register.this, "Error registering new user", Toast.LENGTH_SHORT).show();
                }
            }

            finish();
        });
    }
}
