package com.example.quickcare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AppointmentConfirmationActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appointment_confirmation)

        val doctor = findViewById<TextView>(R.id.txtDoctor)
        val time = findViewById<TextView>(R.id.txtTime)
        val room = findViewById<TextView>(R.id.txtRoom)

        val confirmBtn = findViewById<Button>(R.id.btnConfirm)
        val yesBtn = findViewById<Button>(R.id.btnYes)
        val noBtn = findViewById<Button>(R.id.btnNo)

        // Example appointment details
        doctor.text = "Doctor: Dr. John Smith"
        time.text = "Time: 10:30 AM"
        room.text = "Room: 204"

        confirmBtn.setOnClickListener {
            Toast.makeText(this, "Appointment Confirmed!", Toast.LENGTH_SHORT).show()
        }

        // YES → Go to View Appointment
        yesBtn.setOnClickListener {
            val intent = Intent(this, ViewAppointmentActivity::class.java)
            startActivity(intent)
        }

        // NO → Go back to Main Screen
        noBtn.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}