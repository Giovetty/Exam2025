package com.example.examprep

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.sql.Array

class MainActivity : AppCompatActivity() {
    //Array to store days of weeks
    val days = arrayOf("Monday","Tuesday", "Wednesday","Thursday","Friday","Saturday","Sunday")
    //Arrays for user input (minTem, maxTemp and weather conditions)
    val minTemps = intArrayOf(7)
    val maxTemps = intArrayOf(7)
    val wConditions = Array (7) {""}

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)





        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}