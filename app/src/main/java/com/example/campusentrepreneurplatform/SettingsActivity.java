package com.example.campusentrepreneurplatform;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SwitchCompat;

public class SettingsActivity extends AppCompatActivity {

    Button btnEditProfile;
    Button btnChangePassword;
    Button btnHelp;
    Button btnAbout;
    Button btnLogout;

    SwitchCompat switchNotifications;
    SwitchCompat switchDarkMode;

    SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        // Buttons
        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnChangePassword = findViewById(R.id.btnChangePassword);
        btnHelp = findViewById(R.id.btnHelp);
        btnAbout = findViewById(R.id.btnAbout);
        btnLogout = findViewById(R.id.btnLogout);

        // Switches
        switchNotifications = findViewById(R.id.switchNotifications);
        switchDarkMode = findViewById(R.id.switchDarkMode);

        // Shared Preferences
        preferences = getSharedPreferences("AppSettings", MODE_PRIVATE);

        // Restore Dark Mode state
        boolean darkMode = preferences.getBoolean("DarkMode", false);

        switchDarkMode.setChecked(darkMode);

        AppCompatDelegate.setDefaultNightMode(
                darkMode
                        ? AppCompatDelegate.MODE_NIGHT_YES
                        : AppCompatDelegate.MODE_NIGHT_NO
        );

        // ==========================
        // Edit Profile
        // ==========================
        btnEditProfile.setOnClickListener(v ->
                Toast.makeText(this,
                        "Edit Profile clicked",
                        Toast.LENGTH_SHORT).show());

        // ==========================
        // Change Password
        // ==========================
        btnChangePassword.setOnClickListener(v ->
                Toast.makeText(this,
                        "Change Password clicked",
                        Toast.LENGTH_SHORT).show());

        // ==========================
        // Help
        // ==========================
        btnHelp.setOnClickListener(v ->
                Toast.makeText(this,
                        "Opening Help Center...",
                        Toast.LENGTH_SHORT).show());

        // ==========================
        // About
        // ==========================
        btnAbout.setOnClickListener(v ->
                Toast.makeText(this,
                        "Campus Entrepreneur Platform v1.0",
                        Toast.LENGTH_SHORT).show());

        // ==========================
        // Logout
        // ==========================
        btnLogout.setOnClickListener(v ->
                Toast.makeText(this,
                        "Logged Out",
                        Toast.LENGTH_SHORT).show());

        // ==========================
        // Notifications Switch
        // ==========================
        switchNotifications.setOnCheckedChangeListener((buttonView, isChecked) -> {

            Toast.makeText(
                    this,
                    isChecked
                            ? "Notifications Enabled"
                            : "Notifications Disabled",
                    Toast.LENGTH_SHORT
            ).show();

        });

        // ==========================
        // Dark Mode Switch
        // ==========================
        switchDarkMode.setOnCheckedChangeListener((buttonView, isChecked) -> {

            SharedPreferences.Editor editor = preferences.edit();
            editor.putBoolean("DarkMode", isChecked);
            editor.apply();

            AppCompatDelegate.setDefaultNightMode(
                    isChecked
                            ? AppCompatDelegate.MODE_NIGHT_YES
                            : AppCompatDelegate.MODE_NIGHT_NO
            );

            Toast.makeText(
                    this,
                    isChecked
                            ? "Dark Mode Enabled"
                            : "Dark Mode Disabled",
                    Toast.LENGTH_SHORT
            ).show();

        });

    }
}