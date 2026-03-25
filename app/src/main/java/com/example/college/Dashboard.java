package com.example.college;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.example.college.databinding.ActivityDashboardBinding;

public class Dashboard extends AppCompatActivity {

     ActivityDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.profile.setOnClickListener(view -> {

            Intent intent =new Intent(Dashboard.this,Home.class);
            intent.putExtra("username", getIntent().getStringExtra("username"));
            startActivity(intent);

        });
        binding.logutBtn.setOnClickListener(view -> {
            // Navigate to the login screen or any other appropriate destination
            Intent intent = new Intent(Dashboard.this, Login.class);
            startActivity(intent);
            finish();
        });

        binding.dashboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Dashboard.this,list.class);
                startActivity(intent);
            }
        });

    }
}