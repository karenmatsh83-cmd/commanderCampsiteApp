package com.example.commandercampsite

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_detail)

        val txtDetails = findViewById<TextView>(R.id.txtDetails)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val items = arrayOf(
            "Tent",
            "Marshmallows",
            "Flashlight"
        )

        val categories = arrayOf(
            "Shelter",
            "Food",
            "Safety"
        )

        val quantities = arrayOf(
            1,
            3,
            2
        )

        val comments = arrayOf(
            "4-person waterproof",
            "For S'mores",
            "Check batteries (AA)"
        )

        var details = ""

        for (i in items.indices) {

            details +=
                "Item: ${items[i]}\n" +
                        "Category: ${categories[i]}\n" +
                        "Quantity: ${quantities[i]}\n" +
                        "Comments: ${comments[i]}\n\n"
        }

        txtDetails.text = details

        btnBack.setOnClickListener {
            finish()
        }
    }
}