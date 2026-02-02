package com.example.talego


import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    private lateinit var backButton: View
    private lateinit var settingsButton: View
    private lateinit var aboutTab: LinearLayout
    private lateinit var myStoriesTab: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR

        backButton = findViewById(R.id.backButton)
        settingsButton = findViewById(R.id.settingsButton)
        aboutTab = findViewById(R.id.aboutTab)
        myStoriesTab = findViewById(R.id.myStoriesTab)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        backButton.setOnClickListener { finish() }

        settingsButton.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }
    }
}
