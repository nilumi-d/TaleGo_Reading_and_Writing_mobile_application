package com.example.talego

import android.view.View
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Onboard1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboard1)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR

        // go to onboard 2
        findViewById<TextView>(R.id.tvSkip).setOnClickListener {
            startActivity(Intent(this, Onboard2Activity::class.java))
            finish()
        }

    }
}
