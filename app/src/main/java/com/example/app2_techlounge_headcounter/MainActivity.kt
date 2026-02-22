package com.example.app2_techlounge_headcounter

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var c = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val count: TextView = findViewById(R.id.count)
        val btcIn: Button = findViewById(R.id.btncheckIn)
        val btcOut: Button = findViewById(R.id.btcheckOut)
        count.text = c.toString()

        btcIn.setOnClickListener {
            c += 1
            count.setText(c.toString())
            Toast.makeText(this, "Checkin Successful!", Toast.LENGTH_SHORT).show()
        }

        btcOut.setOnClickListener {
            if (c == 0) {
                Toast.makeText(this, "No one present inside to checkout!", Toast.LENGTH_SHORT).show()
            } else {
                c -= 1
                count.text = c.toString()
                Toast.makeText(this, "Checkout Successful!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
