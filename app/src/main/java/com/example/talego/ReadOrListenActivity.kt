package com.example.talego

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class ReadOrListenActivity : AppCompatActivity() {

    private lateinit var ivBack: ImageView
    private lateinit var cvReadButton: CardView
    private lateinit var cvListenButton: CardView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_read_or_listen)

        initViews()
        setupClickListeners()
    }

    private fun initViews() {
        ivBack = findViewById(R.id.ivBack)
        cvReadButton = findViewById(R.id.cvReadButton)
        cvListenButton = findViewById(R.id.cvListenButton)
    }

    private fun setupClickListeners() {
        ivBack.setOnClickListener {
            finish() // Go back to previous activity
        }

        cvReadButton.setOnClickListener {
            val intent = Intent(this, ReadingActivity::class.java)
            startActivity(intent)
        }

        cvListenButton.setOnClickListener {
            val intent = Intent(this, NowListeningActivity::class.java)
            startActivity(intent)
        }
    }
}
