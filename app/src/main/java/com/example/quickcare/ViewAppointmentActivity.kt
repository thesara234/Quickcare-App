package com.example.quickcare

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ViewAppointmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_appointment)

        val cancelBtn = findViewById<Button>(R.id.btnCancel)
        val adjustBtn = findViewById<Button>(R.id.btnAdjust)
        val emailBtn = findViewById<Button>(R.id.btnEmail)
        val textBtn = findViewById<Button>(R.id.btnText)
        val notificationLayout = findViewById<LinearLayout>(R.id.notificationLayout)

        // When Cancel Appointment clicked
        cancelBtn.setOnClickListener {
            notificationLayout.visibility = View.VISIBLE
            Toast.makeText(this, "Appointment Cancelled", Toast.LENGTH_SHORT).show()
        }

        // When Adjust Appointment clicked
        adjustBtn.setOnClickListener {
            notificationLayout.visibility = View.VISIBLE
            Toast.makeText(this, "Adjust Appointment Selected", Toast.LENGTH_SHORT).show()
        }

        // Send Email
        emailBtn.setOnClickListener {
            Toast.makeText(this, "Email Sent", Toast.LENGTH_SHORT).show()
        }

        // Send Text
        textBtn.setOnClickListener {
            Toast.makeText(this, "Text Message Sent", Toast.LENGTH_SHORT).show()
        }
    }
}