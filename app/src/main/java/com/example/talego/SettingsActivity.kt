package com.example.talego  // CHANGE THIS TO YOUR ACTUAL PACKAGE NAME

import android.view.View
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Switch

class SettingsActivity : AppCompatActivity() {

    // UI components
    private lateinit var ivBack: ImageView
    private lateinit var switchDarkMode: Switch

    // Settings menu items
    private lateinit var layoutProfileSettings: LinearLayout
    private lateinit var layoutNotifications: LinearLayout
    private lateinit var layoutPrivacy: LinearLayout
    private lateinit var layoutBlockedAccounts: LinearLayout
    private lateinit var layoutMutedAccounts: LinearLayout
    private lateinit var layoutWriteStories: LinearLayout
    private lateinit var layoutLogOut: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // when click Write Stories option nav to that page
        /*findViewById<LinearLayout>(R.id.layoutWriteStories).setOnClickListener {
            startActivity(Intent(this, WriteStoryActivity::class.java))
        }
*/
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR

        // Initialize views
        initViews()

        // Setup click listeners
        setupClickListeners()

        // Load saved preferences
        //loadPreferences()
    }

    private fun initViews() {
        try {
            // Back button
            ivBack = findViewById(R.id.ivBack)

            // Dark mode switch
            switchDarkMode = findViewById(R.id.switchDarkMode)

            // Settings menu items
            layoutProfileSettings = findViewById(R.id.layoutProfileSettings)
            layoutNotifications = findViewById(R.id.layoutNotifications)
            layoutPrivacy = findViewById(R.id.layoutPrivacy)
            layoutBlockedAccounts = findViewById(R.id.layoutBlockedAccounts)
            layoutMutedAccounts = findViewById(R.id.layoutMutedAccounts)
            layoutWriteStories = findViewById(R.id.layoutWriteStories)
            layoutLogOut = findViewById(R.id.layoutLogOut)

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Error initializing views", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupClickListeners() {
        // Back button
        ivBack.setOnClickListener {
            finish() // Go back to previous screen
        }

        /*// Dark Mode Switch
        switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                Toast.makeText(this, "Dark Mode: On", Toast.LENGTH_SHORT).show()
                // TODO: Apply dark theme
                saveDarkModePreference(true)
            } else {
                Toast.makeText(this, "Dark Mode: Off", Toast.LENGTH_SHORT).show()
                // TODO: Apply light theme
                saveDarkModePreference(false)
            }
        }*/

        /*// Profile & Account Settings
        layoutProfileSettings.setOnClickListener {
            Toast.makeText(this, "Profile & Account Settings clicked", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to profile settings
            // val intent = Intent(this, ProfileSettingsActivity::class.java)
            // startActivity(intent)
        }

        // Notifications
        layoutNotifications.setOnClickListener {
            Toast.makeText(this, "Notifications clicked", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to notifications settings
            // val intent = Intent(this, NotificationsActivity::class.java)
            // startActivity(intent)
        }

        // Privacy
        layoutPrivacy.setOnClickListener {
            Toast.makeText(this, "Privacy clicked", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to privacy settings
            // val intent = Intent(this, PrivacyActivity::class.java)
            // startActivity(intent)
        }

        // Blocked Accounts
        layoutBlockedAccounts.setOnClickListener {
            Toast.makeText(this, "Blocked Accounts clicked", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to blocked accounts
            // val intent = Intent(this, BlockedAccountsActivity::class.java)
            // startActivity(intent)
        }

        // Muted Accounts
        layoutMutedAccounts.setOnClickListener {
            Toast.makeText(this, "Muted Accounts clicked", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to muted accounts
            // val intent = Intent(this, MutedAccountsActivity::class.java)
            // startActivity(intent)
        }*/

        // Write Stories
        layoutWriteStories.setOnClickListener {
            Toast.makeText(this, "Write Stories clicked", Toast.LENGTH_SHORT).show()
            // TODO: Navigate to write stories
             val intent = Intent(this, WriteStoryActivity::class.java)
             startActivity(intent)
        }

        // Log Out
        layoutLogOut.setOnClickListener {
            showLogoutConfirmation()
        }
    }

    private fun showLogoutConfirmation() {
        // Show confirmation dialog
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Log Out")
            .setMessage("Are you sure you want to log out?")
            .setPositiveButton("Log Out") { _, _ ->
                performLogout()
            }
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun performLogout() {
        // Clear saved preferences
        clearUserPreferences()

        // Show logout message
        //Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show()

        // Navigate back to login screen
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    /*private fun saveDarkModePreference(isDarkMode: Boolean) {
        val sharedPreferences = getSharedPreferences("SettingsPrefs", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.putBoolean("dark_mode", isDarkMode)
        editor.apply()
    }
*/
    /*private fun loadPreferences() {
        val sharedPreferences = getSharedPreferences("SettingsPrefs", MODE_PRIVATE)
        val isDarkMode = sharedPreferences.getBoolean("dark_mode", false)
        switchDarkMode.isChecked = isDarkMode
    }*/

    private fun clearUserPreferences() {
        // Clear login preferences
        val loginPrefs = getSharedPreferences("LoginPrefs", MODE_PRIVATE)
        loginPrefs.edit().clear().apply()

        // Clear settings preferences
        val settingsPrefs = getSharedPreferences("SettingsPrefs", MODE_PRIVATE)
        settingsPrefs.edit().clear().apply()
    }


    // Handle back button press
    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}