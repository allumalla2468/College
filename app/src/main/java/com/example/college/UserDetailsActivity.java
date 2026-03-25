//package com.example.college;
//
//import android.os.Bundle;
//import android.util.Log;
//import android.widget.TextView;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//import org.json.JSONException;
//import org.json.JSONObject;
//
//public class UserDetailsActivity extends AppCompatActivity {
//
//    TextView usernameTextView, emailTextView, phoneTextView, ageTextView, addressTextView;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_user_details);
//
//        // Initialize TextViews
//        usernameTextView = findViewById(R.id.lsername);
//        emailTextView = findViewById(R.id.lemail);
//        phoneTextView = findViewById(R.id.lphone);
//        ageTextView = findViewById(R.id.lage);
//        addressTextView = findViewById(R.id.laddress);
//
//        // Retrieve username and user details from intent extras
//        String username = getIntent().getStringExtra("username");
//        String userDetailsJson = getIntent().getStringExtra("userDetails");
//
//        Log.d("DATA", userDetailsJson);
//
//        if (userDetailsJson != null) {
//            try {
//                // Parse the JSON string containing user details
//                Log.d("DATA",username);
//                JSONObject userDetails = new JSONObject(userDetailsJson);
//
//                // Display user details
//                usernameTextView.setText("Username: " + username);
//                emailTextView.setText("Email: " + userDetails.getString("email"));
//                phoneTextView.setText("Phone: " + userDetails.getString("phone"));
//                ageTextView.setText("Age: " + userDetails.getString("age"));
//                addressTextView.setText("Address: " + userDetails.getString("address"));
//
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//        } else {
//            // Handle the case when userDetailsJson is null or empty
//            Log.e("UserDetailsActivity", "Error: userDetailsJson is null or empty");
//        }
//    }
//}
