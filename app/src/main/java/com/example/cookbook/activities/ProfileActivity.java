package com.example.cookbook.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.cookbook.R;

public class ProfileActivity extends AppCompatActivity {
    
    private ImageView backButton;
    private ImageView settingsButton;
    private TextView profileName;
    private TextView profileEmail;
    private TextView recipesCount;
    private TextView favoritesCount;
    private View editProfileItem;
    private View privacyItem;
    private View helpItem;
    private Button logoutButton;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        
        backButton = findViewById(R.id.profile_back_button);
        settingsButton = findViewById(R.id.profile_settings);
        profileName = findViewById(R.id.profile_name);
        profileEmail = findViewById(R.id.profile_email);
        recipesCount = findViewById(R.id.recipes_count);
        favoritesCount = findViewById(R.id.favorites_count);
        editProfileItem = findViewById(android.R.id.button1);
        privacyItem = findViewById(android.R.id.button2);
        helpItem = findViewById(android.R.id.button3);
        logoutButton = findViewById(R.id.logout_button);
        
        setupClickListeners();
        loadProfileData();
    }
    
    private void loadProfileData() {
        profileName.setText("Meerab Fatima");
        profileEmail.setText("chef@cookbook.com");
        recipesCount.setText("7");
        favoritesCount.setText("12");
    }
    
    private void setupClickListeners() {
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        
        settingsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Settings feature coming soon", Toast.LENGTH_SHORT).show();
            }
        });
        
        findViewById(R.id.edit_profile_item).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Edit Profile feature coming soon", Toast.LENGTH_SHORT).show();
            }
        });
        
        findViewById(R.id.privacy_item).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Privacy & Security feature coming soon", Toast.LENGTH_SHORT).show();
            }
        });
        
        findViewById(R.id.help_item).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Help & Support feature coming soon", Toast.LENGTH_SHORT).show();
            }
        });
        
        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performLogout();
            }
        });
    }
    
    private void performLogout() {
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
    
    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}