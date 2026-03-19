package com.sellsight.app

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Load XML layout
        setContentView(R.layout.activity_main)

        // Find Login Button
        val loginBtn = findViewById<Button>(R.id.loginBtn)

        // Button click event
        loginBtn.setOnClickListener {
            Toast.makeText(this, "Login Clicked!", Toast.LENGTH_SHORT).show()
        }
    }
}