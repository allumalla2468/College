package com.example.college;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatEditText;

import com.example.college.database.DatabaseHelper;
import com.example.college.databinding.ActivityLoginBinding;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public class Login extends AppCompatActivity {

    ActivityLoginBinding binding;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dbHelper = new DatabaseHelper(this);

        binding.loginBtn.setOnClickListener(view -> {
            String usernameValue = binding.username.getText().toString();
            String passwordValue = binding.password.getText().toString();

            // Basic validation
            if (TextUtils.isEmpty(usernameValue) || TextUtils.isEmpty(passwordValue)) {
                Toast.makeText(Login.this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Authenticate user from SQLite database
            boolean isAuthenticated = dbHelper.authenticateUser(usernameValue, passwordValue);
            if (isAuthenticated) {
                Intent intent = new Intent(Login.this, Dashboard.class);
                intent.putExtra("username", usernameValue);
                startActivity(intent);
                // Finish the current activity to prevent going back to the login screen
            } else {
                Toast.makeText(Login.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        });

        binding.textId.setOnClickListener(view -> {
            startActivity(new Intent(Login.this, Register.class));
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Clear input fields when the activity is resumed
        binding.username.setText("");
        binding.password.setText("");
    }
}



//package com.example.college;
//
//import android.content.Intent;
//import android.content.SharedPreferences;
//import android.os.Bundle;
//import android.text.TextUtils;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.appcompat.widget.AppCompatButton;
//import androidx.appcompat.widget.AppCompatEditText;
//
//import com.example.college.model.User;
//
//import org.json.JSONArray;
//import org.json.JSONException;
//import org.json.JSONObject;
//
//public class Login extends AppCompatActivity {
//
//    AppCompatButton login_btn;
//    AppCompatEditText username, password;
//    SharedPreferences sharedPreferences;
//
//    TextView text_id;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_login);
//
//        sharedPreferences = getSharedPreferences("User", MODE_PRIVATE);
//
//        login_btn = findViewById(R.id.login_btn);
//        username = findViewById(R.id.username);
//        password = findViewById(R.id.password);
//        text_id = findViewById(R.id.text_id);
//
//        login_btn.setOnClickListener(view -> {
//            String usernameValue = username.getText().toString();
//            String passwordValue = password.getText().toString();
//
//            // Basic validation
//            if (TextUtils.isEmpty(usernameValue) || TextUtils.isEmpty(passwordValue)) {
//                Toast.makeText(Login.this, "Please enter username and password", Toast.LENGTH_SHORT).show();
//                return;
//            }
//
//            // Fetch users array from SharedPreferences
//            String usersJson = sharedPreferences.getString("users", "[]");
//            JSONArray usersArray;
//            try {
//                usersArray = new JSONArray(usersJson);
//            } catch (JSONException e) {
//                e.printStackTrace();
//                usersArray = new JSONArray();
//            }
//
//            // Check if username exists and password matches
//            boolean userFound = false;
//            for (int i = 0; i < usersArray.length(); i++) {
//                try {
//                    JSONObject userObject = usersArray.getJSONObject(i);
//                    String storedUsername = userObject.getString("username");
//                    String storedPassword = userObject.getString("password");
//                    if (storedUsername.equals(usernameValue) && storedPassword.equals(passwordValue)) {
//                        userFound = true;
//                        break;
//                    }
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//            }
//
//            if (userFound) {
//                // If login successful, navigate to the home activity
//                Intent intent = new Intent(Login.this, Home.class);
//                startActivity(intent);
//
//            } else {
//                Toast.makeText(Login.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
//            }
//        });
//
//
//                    text_id.setOnClickListener(view -> {
//            Intent intent = new Intent(Login.this,Register.class);
//            startActivity(intent);
//        });
//
//
//    }
//}
//


//
//// Login.java
//package com.example.college;
//
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.appcompat.widget.AppCompatButton;
//
//import android.content.Intent;
//import android.content.SharedPreferences;
//import android.os.Bundle;
//import android.text.TextUtils;
//import android.util.Log;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import com.google.android.material.textfield.TextInputEditText;
//
//public class Login extends AppCompatActivity {
//
//    AppCompatButton login_btn;
//    TextInputEditText username, password;
//    SharedPreferences sharedPreferences;
//
//    TextView text_id;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_login);
//
//        login_btn = findViewById(R.id.login_btn);
//        username = findViewById(R.id.username);
//        password = findViewById(R.id.password);
//        text_id = findViewById(R.id.text_id);
//
//        sharedPreferences = getSharedPreferences("User", MODE_PRIVATE);
//
//        login_btn.setOnClickListener(view -> {
//            String usernameValue = username.getText().toString();
//            String passwordValue = password.getText().toString();
//
//            Log.d("Login", "Entered Username: " + usernameValue);
//            Log.d("Login", "Entered Password: " + passwordValue);
//
//            String registeredUsername = sharedPreferences.getString(usernameValue + "_email", "");
//            String registeredPassword = sharedPreferences.getString(usernameValue + "_password", "");
//
//            Log.d("Login", "Stored Username: " + registeredUsername);
//            Log.d("Login", "Stored Password: " + registeredPassword);
//
//            if (TextUtils.isEmpty(usernameValue) || TextUtils.isEmpty(passwordValue)) {
//                Toast.makeText(Login.this, "Please enter username and password", Toast.LENGTH_SHORT).show();
//                return;
//            }
//
//            if (usernameValue.equals(registeredUsername) && passwordValue.equals(registeredPassword)) {
//                // Successful login
//                Intent intent = new Intent(Login.this, Home.class);
//                startActivity(intent);
//                // Finish the current activity to prevent going back to login after successful login
//            } else {
//                // Invalid login
//                Toast.makeText(Login.this, "Invalid username or password", Toast.LENGTH_SHORT).show();
//            }
//        });
//
//
//        text_id.setOnClickListener(view -> {
//            Intent intent = new Intent(Login.this,Register.class);
//            startActivity(intent);
//        });
//    }
//}
