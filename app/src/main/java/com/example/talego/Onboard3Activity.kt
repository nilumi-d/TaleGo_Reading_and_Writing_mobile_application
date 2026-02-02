package com.example.talego

import android.view.View
import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import com.google.android.material.button.MaterialButton
import androidx.appcompat.app.AppCompatActivity

class Onboard3Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboard3)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR

        //go to Sign Up page
        findViewById<MaterialButton>(R.id.btnDone3).setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
            finish()
        }

        // Back arrow -> return to Onboard2
        findViewById<TextView?>(R.id.tvBack3)?.setOnClickListener {
            startActivity(Intent(this, Onboard2Activity::class.java))
            finish()
        }
    }
}
