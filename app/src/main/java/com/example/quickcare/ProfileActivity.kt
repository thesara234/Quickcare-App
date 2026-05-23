package com.example.quickcare

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val name = findViewById<EditText>(R.id.profileName)
        val phone = findViewById<EditText>(R.id.profilePhone)
        val email = findViewById<EditText>(R.id.profileEmail)
        val btnSave = findViewById<Button>(R.id.btnSaveProfile)

        btnSave.setOnClickListener {

            val userName = name.text.toString()
            val userPhone = phone.text.toString()
            val userEmail = email.text.toString()

            Toast.makeText(
                this,
                "Profile Saved\nName: $userName",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}