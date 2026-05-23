package com.example.quickcare

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class SelectDoctorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_select_doctor)

        val doctor1 = findViewById<LinearLayout>(R.id.doc1)
        val doctor2 = findViewById<LinearLayout>(R.id.doc2)
        val doctor3 = findViewById<LinearLayout>(R.id.doc3)

        // onClick event
        doctor1.setOnClickListener {
            openDatePicker("Dr. Sarah Evans")
        }

        doctor2.setOnClickListener {
            openDatePicker("Dr. John Smith")
        }

        doctor3.setOnClickListener {
            openDatePicker("Dr. Alice Brown")
        }

        // onLongClick event
        doctor1.setOnLongClickListener {
            Toast.makeText(this,"Cardiologist selected",Toast.LENGTH_SHORT).show()
            true
        }

        doctor2.setOnLongClickListener {
            Toast.makeText(this,"Dermatologist selected",Toast.LENGTH_SHORT).show()
            true
        }

        doctor3.setOnLongClickListener {
            Toast.makeText(this,"Pediatrician selected",Toast.LENGTH_SHORT).show()
            true
        }
    }

    private fun openDatePicker(doctorName: String) {

        val calendar = Calendar.getInstance()

        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePicker = DatePickerDialog(
            this,
            { _, y, m, d ->

                val date = "$d/${m + 1}/$y"
                openTimePicker(doctorName, date)

            }, year, month, day
        )

        datePicker.show()
    }

    private fun openTimePicker(doctorName: String, date: String) {

        val calendar = Calendar.getInstance()

        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val minute = calendar.get(Calendar.MINUTE)

        val timePicker = TimePickerDialog(
            this,
            { _, h, m ->

                val time = "$h:$m"

                Toast.makeText(
                    this,
                    "Doctor: $doctorName\nDate: $date\nTime: $time",
                    Toast.LENGTH_LONG
                ).show()

            }, hour, minute, true
        )

        timePicker.show()
    }
}