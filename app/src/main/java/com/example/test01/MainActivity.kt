package com.example.test01


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Get references to the views
        val nameEditText = findViewById<EditText>(R.id.editTextName)
        val passwordEditText = findViewById<EditText>(R.id.editTextPassword)
        val submitButton = findViewById<Button>(R.id.button)

        // Set a click listener on the button
        submitButton.setOnClickListener {
            val name = nameEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()
            if (name.isEmpty() || password.isEmpty()) {
                // If either field is empty, show a Toast or message
                Toast.makeText(this, "Please type both Name and Password", Toast.LENGTH_SHORT).show()

            }else {
                // Example action: show a toast
                Toast.makeText(this, "Name: $name\nPassword: $password", Toast.LENGTH_SHORT).show()
            }
        }

    }
}
