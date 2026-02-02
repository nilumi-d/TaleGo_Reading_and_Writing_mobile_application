package com.example.talego

import android.view.View
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import android.widget.ImageButton

class LoginActivity : AppCompatActivity() {

    // UI components
    private lateinit var etUsername: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var cbRememberMe: CheckBox
    private lateinit var btnLogin: Button
    private lateinit var tvForgotPassword: TextView
    private lateinit var btnFacebook: ImageButton
    private lateinit var btnGoogle: ImageButton
    private lateinit var tvSignUp: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        // Initialize UI components
        initViews()

        // Set up click listeners
        setupClickListeners()
    }

    private fun initViews() {
        try {
            etUsername = findViewById(R.id.etUsername)
            etPassword = findViewById(R.id.etPassword)
            cbRememberMe = findViewById(R.id.cbRememberMe)
            btnLogin = findViewById(R.id.btnLogin)
            tvForgotPassword = findViewById(R.id.tvForgotPassword)
            btnFacebook = findViewById(R.id.btnFacebook)
            btnGoogle = findViewById(R.id.btnGoogle)
            tvSignUp = findViewById(R.id.tvSignUp)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun setupClickListeners() {
        // Login button click
        btnLogin.setOnClickListener {
            handleLogin()
        }

        // Forgot password click
        tvForgotPassword.setOnClickListener {
            // Navigate to forgot password screen or show dialog
            Toast.makeText(this, "Forgot Password clicked", Toast.LENGTH_SHORT).show()
            // Add your forgot password logic here
        }

        // Facebook login click
        btnFacebook.setOnClickListener {
            handleFacebookLogin()
        }

        // Google login click
        btnGoogle.setOnClickListener {
            handleGoogleLogin()
        }

        // Sign up click
        tvSignUp.setOnClickListener {
            navigateToSignUp()
        }
    }

    private fun navigateToSignUp() {
        // TODO: Navigate to sign up activity
        Toast.makeText(this, "Navigate to Sign Up", Toast.LENGTH_SHORT).show()
        // val intent = Intent(this, SignUpActivity::class.java)
        // startActivity(intent)
    }

    private fun handleLogin() {
        val username = etUsername.text.toString().trim()
        val password = etPassword.text.toString().trim()

        // Basic validation
        if (username.isEmpty()) {
            etUsername.error = "Username is required"
            etUsername.requestFocus()
            return
        }

        if (password.isEmpty()) {
            etPassword.error = "Password is required"
            etPassword.requestFocus()
            return
        }

        // Check remember me status
        val rememberMe = cbRememberMe.isChecked

        // TODO: Implement actual login logic here
        // For testing, accept any non-empty credentials
        // Change this logic based on your requirements

        // Option 1: Accept any credentials (for testing)
        Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()

        // Save remember me preference if needed
        if (rememberMe) {
            saveLoginCredentials(username, password)
        }

        // Navigate to main/home activity
        navigateToHome()

        // Option 2: If you want specific credentials, uncomment below:
        /*
        if (username == "admin" && password == "password") {
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show()

            if (rememberMe) {
                saveLoginCredentials(username, password)
            }

            navigateToHome()
        } else {
            Toast.makeText(this, "Invalid credentials", Toast.LENGTH_SHORT).show()
        }
        */
    }

    private fun handleFacebookLogin() {
        // TODO: Implement Facebook login
        Toast.makeText(this, "Facebook Login clicked", Toast.LENGTH_SHORT).show()
        // Add Facebook SDK integration here
    }

    private fun handleGoogleLogin() {
        // TODO: Implement Google login
        Toast.makeText(this, "Google Login clicked", Toast.LENGTH_SHORT).show()
        // Add Google Sign-In integration here
    }

    private fun navigateToHome() {
        // Navigate to home/main activity
        // Replace "MainActivity" with your actual home activity name
        try {
            val intent = Intent(this, HomepageActivity::class.java)
            startActivity(intent)
            finish() // Close login activity so user can't go back
        } catch (e: Exception) {
            // If MainActivity doesn't exist yet, show a message
            Toast.makeText(this, "Navigating to Home Page...", Toast.LENGTH_LONG).show()
            // You can create MainActivity later
        }
    }

    private fun saveLoginCredentials(username: String, password: String) {
        // Save credentials using SharedPreferences
        val sharedPreferences = getSharedPreferences("LoginPrefs", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.putString("username", username)
        editor.putString("password", password)
        editor.putBoolean("remember_me", true)
        editor.apply()
    }

    private fun loadSavedCredentials() {
        // Load saved credentials if remember me was checked
        val sharedPreferences = getSharedPreferences("LoginPrefs", MODE_PRIVATE)
        val rememberMe = sharedPreferences.getBoolean("remember_me", false)

        if (rememberMe) {
            val savedUsername = sharedPreferences.getString("username", "")
            val savedPassword = sharedPreferences.getString("password", "")

            etUsername.setText(savedUsername)
            etPassword.setText(savedPassword)
            cbRememberMe.isChecked = true
        }
    }

    /*override fun onResume() {
        super.onResume()
        // Load saved credentials when activity resumes
        loadSavedCredentials()
    }*/

    override fun onResume() {
        super.onResume()
        // Keep fields blank by default; don't auto-load
        // loadSavedCredentials()   // ⛔ remove or comment this out
    }
}