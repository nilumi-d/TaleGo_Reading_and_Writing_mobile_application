package com.example.talego

import android.view.View
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.SeekBar
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class NowListeningActivity : AppCompatActivity() {

    private lateinit var backButton: ImageView
    private lateinit var switchToReadingButton: TextView
    private lateinit var bookCover: ImageView
    private lateinit var bookTitle: TextView
    private lateinit var authorName: TextView
    private lateinit var chapterTitle: TextView
    private lateinit var chapterContent: TextView
    private lateinit var progressSeekBar: SeekBar
    private lateinit var currentTimeText: TextView
    private lateinit var totalTimeText: TextView
    private lateinit var previousButton: ImageButton
    private lateinit var playPauseButton: ImageButton
    private lateinit var nextButton: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_now_listening)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR

        initViews()
        setupClickListeners()
    }

    private fun initViews() {
        backButton = findViewById(R.id.backButton)
        switchToReadingButton = findViewById(R.id.switchToReadingButton)
        bookCover = findViewById(R.id.bookCover)
        bookTitle = findViewById(R.id.bookTitle)
        authorName = findViewById(R.id.authorName)
        chapterTitle = findViewById(R.id.chapterTitle)
        chapterContent = findViewById(R.id.chapterContent)
        progressSeekBar = findViewById(R.id.progressSeekBar)
        currentTimeText = findViewById(R.id.currentTimeText)
        totalTimeText = findViewById(R.id.totalTimeText)
        previousButton = findViewById(R.id.previousButton)
        playPauseButton = findViewById(R.id.playPauseButton)
        nextButton = findViewById(R.id.nextButton)
    }

    private fun setupClickListeners() {

        backButton.setOnClickListener {
            val intent = Intent(this, HomepageActivity::class.java)
            startActivity(intent)
            finish()
        }
        switchToReadingButton.setOnClickListener {
            val intent = Intent(this, ReadingActivity::class.java)
            startActivity(intent)
            finish()
        }

    }

    override fun onBackPressed() {
        super.onBackPressed()
        val intent = Intent(this, HomepageActivity::class.java)
        startActivity(intent)
        finish()
    }
}