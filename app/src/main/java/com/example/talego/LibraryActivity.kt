package com.example.talego

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class LibraryActivity : AppCompatActivity() {

    private lateinit var currentReadsTab: LinearLayout
    private lateinit var readingListsTab: LinearLayout
    private lateinit var currentReadsText: TextView
    private lateinit var readingListsText: TextView
    private lateinit var currentReadsIndicator: View
    private lateinit var readingListsIndicator: View
    private lateinit var currentReadsContent: LinearLayout
    private lateinit var readingListsContent: LinearLayout

    private var isCurrentReadsSelected = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_library)

        initViews()
        setupClickListeners()
        setupBottomNavigation()
    }

    private fun initViews() {
        currentReadsTab = findViewById(R.id.currentReadsTab)
        readingListsTab = findViewById(R.id.readingListsTab)
        currentReadsText = findViewById(R.id.currentReadsText)
        readingListsText = findViewById(R.id.readingListsText)
        currentReadsIndicator = findViewById(R.id.currentReadsIndicator)
        readingListsIndicator = findViewById(R.id.readingListsIndicator)
        currentReadsContent = findViewById(R.id.currentReadsContent)
        readingListsContent = findViewById(R.id.readingListsContent)
    }

    private fun setupClickListeners() {
        currentReadsTab.setOnClickListener {
            selectCurrentReadsTab()
        }

        readingListsTab.setOnClickListener {
            selectReadingListsTab()
        }
    }

    private fun selectCurrentReadsTab() {
        if (isCurrentReadsSelected) return

        isCurrentReadsSelected = true

        // Update tab appearance
        currentReadsText.setTextColor(ContextCompat.getColor(this, R.color.text_secondary))
        readingListsText.setTextColor(ContextCompat.getColor(this, R.color.text_light))

        currentReadsIndicator.setBackgroundColor(ContextCompat.getColor(this, R.color.primary_orange))
        readingListsIndicator.setBackgroundColor(ContextCompat.getColor(this, android.R.color.transparent))

        // Update content visibility
        currentReadsContent.visibility = View.VISIBLE
        readingListsContent.visibility = View.GONE
    }

    private fun selectReadingListsTab() {
        if (!isCurrentReadsSelected) return

        isCurrentReadsSelected = false

        // Update tab appearance
        currentReadsText.setTextColor(ContextCompat.getColor(this, R.color.text_light))
        readingListsText.setTextColor(ContextCompat.getColor(this, R.color.text_secondary))

        currentReadsIndicator.setBackgroundColor(ContextCompat.getColor(this, android.R.color.transparent))
        readingListsIndicator.setBackgroundColor(ContextCompat.getColor(this, R.color.primary_orange))

        // Update content visibility
        currentReadsContent.visibility = View.GONE
        readingListsContent.visibility = View.VISIBLE
    }

    private fun setupBottomNavigation() {
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            navigateToHome()
        }
    }

    private fun navigateToHome() {
        val intent = Intent(this, HomepageActivity::class.java)
        startActivity(intent)
    }

}