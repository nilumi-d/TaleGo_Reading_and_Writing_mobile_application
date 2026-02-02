package com.example.talego

import android.content.Intent
import android.view.View
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout

class HomepageActivity : AppCompatActivity() {

    // UI components
    private lateinit var btnTryPremium: Button
    private lateinit var btnReadNow: Button
    private lateinit var ivProfile: ImageView

    // Featured book images
    private lateinit var ivFeaturedBook1: ImageView
    private lateinit var ivFeaturedBook2: ImageView
    private lateinit var ivFeaturedBook3: ImageView

    // Top picks book images
    private lateinit var ivTopBook1: ImageView
    private lateinit var ivTopBook2: ImageView
    private lateinit var ivTopBook3: ImageView
    private lateinit var ivTopBook4: ImageView

    // Bottom navigation
    private lateinit var navHome: LinearLayout
    private lateinit var navSearch: LinearLayout
    private lateinit var navLibrary: LinearLayout
    private lateinit var navNotifications: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_homepage)

        // Black status bar icon
        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR

        initViews()
        setupClickListeners()
    }

    private fun initViews() {
        try {
            // Buttons
            btnTryPremium = findViewById(R.id.btnTryPremium)
            btnReadNow = findViewById(R.id.btnReadNow)
            ivProfile = findViewById(R.id.ivProfile)

            // Featured books
            ivFeaturedBook1 = findViewById(R.id.ivFeaturedBook1)
            ivFeaturedBook2 = findViewById(R.id.ivFeaturedBook2)
            ivFeaturedBook3 = findViewById(R.id.ivFeaturedBook3)

            // Top picks books
            ivTopBook1 = findViewById(R.id.ivTopBook1)
            ivTopBook2 = findViewById(R.id.ivTopBook2)
            ivTopBook3 = findViewById(R.id.ivTopBook3)
            ivTopBook4 = findViewById(R.id.ivTopBook4)

            // Bottom navigation
            navHome = findViewById(R.id.navHome)
            navSearch = findViewById(R.id.navSearch)
            navLibrary = findViewById(R.id.navLibrary)
            navNotifications = findViewById(R.id.navNotifications)

        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(this, "Error initializing views", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupClickListeners() {

        ivProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
            finish()
        }

        ivTopBook2.setOnClickListener {
            val intent = Intent(this, ReadOrListenActivity::class.java)
            startActivity(intent)
            finish()
        }

        navLibrary.setOnClickListener {
            val intent = Intent(this, LibraryActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    // Load book images
    private fun loadBookImages() {
        try {
            ivFeaturedBook1.setImageResource(R.drawable.book5)
            ivFeaturedBook2.setImageResource(R.drawable.book6)
            ivFeaturedBook3.setImageResource(R.drawable.book7)

            ivTopBook1.setImageResource(R.drawable.book1)
            ivTopBook2.setImageResource(R.drawable.book2)
            ivTopBook3.setImageResource(R.drawable.book3)
            ivTopBook4.setImageResource(R.drawable.book4)

            ivProfile.setImageResource(R.drawable.logo_profile)

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onResume() {
        super.onResume()
        loadBookImages()
    }
}