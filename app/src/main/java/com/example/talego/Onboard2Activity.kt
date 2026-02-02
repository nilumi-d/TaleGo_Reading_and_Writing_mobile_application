package com.example.talego

import android.view.View
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Onboard2Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboard2)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR

        // go to onboard 3
        findViewById<TextView>(R.id.tvSkip2).setOnClickListener {
            startActivity(Intent(this, Onboard3Activity::class.java))
            finish()
        }

        //back to onboard 1
        findViewById<TextView?>(R.id.tvBack2)?.setOnClickListener {
            startActivity(Intent(this, Onboard1Activity::class.java))
            finish()
        }

    }
}
