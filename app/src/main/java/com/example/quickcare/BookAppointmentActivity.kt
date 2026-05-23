package com.example.quickcare

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class BookAppointmentActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_appointment)

        val selectDoctor = findViewById<Button>(R.id.selectDoctor)

        selectDoctor.setOnClickListener {

            val intent = Intent(this, SelectDoctorActivity::class.java)
            startActivity(intent)

        }
    }
}