package com.example.talego

import android.view.View
import android.content.Intent
import android.os.Bundle
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        window.decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR

        val etName = findViewById<TextInputEditText>(R.id.etName)
        val etEmail = findViewById<TextInputEditText>(R.id.etEmail)
        val cbRemember = findViewById<CheckBox>(R.id.cbRemember)
        val btnSignUp = findViewById<MaterialButton>(R.id.btnSignUp)
        val tvLoginLink = findViewById<TextView>(R.id.tvLoginLink)
        //val ivFacebook = findViewById<ImageView>(R.id.ivFacebook)
        //val ivGoogle = findViewById<ImageView>(R.id.ivGoogle)

        btnSignUp.setOnClickListener {
            val name = etName.text?.toString()?.trim().orEmpty()
            val email = etEmail.text?.toString()?.trim().orEmpty()
            val remember = cbRemember.isChecked

            Toast.makeText(
                this,
                "Sign Up → name: $name, email: $email, remember: $remember",
                Toast.LENGTH_SHORT
            ).show()
        }

        tvLoginLink.setOnClickListener {
            // Navigate to LoginActivity
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)

            // Optional: prevent back button from returning to SignUp
            // finish()
        }

        /*ivFacebook.setOnClickListener {
            Toast.makeText(this, "Facebook clicked", Toast.LENGTH_SHORT).show()
        }

        ivGoogle.setOnClickListener {
            Toast.makeText(this, "Google clicked", Toast.LENGTH_SHORT).show()
        }*/
    }
}
