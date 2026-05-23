package com.example.quickcare

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnBook = findViewById<Button>(R.id.btnBook)
        val btnView = findViewById<Button>(R.id.btnView)
        val btnCall = findViewById<Button>(R.id.btnCall)
        val btnMap = findViewById<Button>(R.id.btnMap)
        val btnWebsite = findViewById<Button>(R.id.btnWebsite)
        val btnConfirmed = findViewById<Button>(R.id.btnConfirmed)
        val btnProfile = findViewById<Button>(R.id.btnProfile)

        // Book Appointment
        btnBook.setOnClickListener {
            val intent = Intent(this, BookAppointmentActivity::class.java)
            startActivity(intent)
        }

        // View Appointment
        btnView.setOnClickListener {
            val intent = Intent(this, ViewAppointmentActivity::class.java)
            startActivity(intent)
        }

        // Call Clinic
        btnCall.setOnClickListener {
            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:0112345678")
            startActivity(intent)
        }

        // Open Map
        btnMap.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("geo:0,0?q=Clinic")
            startActivity(intent)
        }

        // Open Website
        btnWebsite.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.avondalehealth.co.nz/")
            )
            startActivity(intent)
        }

        // Confirmed Appointment Screen
        btnConfirmed.setOnClickListener {
            val intent = Intent(this, AppointmentConfirmationActivity::class.java)
            startActivity(intent)
        }

        // Profile Screen
        btnProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}