package com.example.talego

import android.view.View
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import android.text.SpannableString
import android.text.Spanned
import android.text.style.StyleSpan
import android.graphics.Typeface

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR

        val logo = findViewById<ImageView>(R.id.logoImage)
        val appName = findViewById<TextView>(R.id.appName)

        // Logo: zoom in/out once
        val zoomAnim = AnimationUtils.loadAnimation(this, R.anim.zoom_in_out)
        logo.startAnimation(zoomAnim)

        // Show "TaleGo" with custom styling (Tale=Bold, Go=Bold+Italic) + fade-in
        Handler(Looper.getMainLooper()).postDelayed({
            // Build styled "TaleGo"
            val brand = SpannableString("TaleGo").apply {
                // Tale
                setSpan(StyleSpan(Typeface.BOLD), 0, 4, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
                // Go
                setSpan(StyleSpan(Typeface.BOLD_ITALIC), 4, 6, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            }
            appName.text = brand
            // Optional: ensure brand orange color programmatically (can also set in XML)
            appName.setTextColor(ContextCompat.getColor(this, R.color.ob_button_orange))

            appName.visibility = TextView.VISIBLE
            val fadeAnim = AnimationUtils.loadAnimation(this, R.anim.fade_in)
            appName.startAnimation(fadeAnim)
        }, 1000) // start text fade ~1s in

        // After 5s total, go to Onboard1 with a smooth fade transition
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, Onboard1Activity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }, 5000)
    }
}
