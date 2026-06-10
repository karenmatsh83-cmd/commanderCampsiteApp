package com.example.commandercampsite

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val txtTotal = findViewById<TextView>(R.id.txtTotal)
        val btnDetails = findViewById<Button>(R.id.btnDetails)

        val quantities = arrayOf(
            1,
            3,
            2
        )

        var totalItems = 0

        for (quantity in quantities) {
            totalItems += quantity
        }

        txtTotal.text = "Total Items Packed: $totalItems"

        btnDetails.setOnClickListener {
            startActivity(Intent(this, DetailActivity::class.java))
        }
    }
}