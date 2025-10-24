package com.example.smarttasksforgotpassword

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ResetPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_reset_password)

        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val edtConfirmPassword = findViewById<EditText>(R.id.edtConfirmPassword)
        val btnNext = findViewById<Button>(R.id.btnNext)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        val email = intent.getStringExtra("email")
        val code = intent.getStringExtra("code")

        btnBack.setOnClickListener {
            finish()
        }

        btnNext.setOnClickListener {
            val pass = edtPassword.text.toString()
            val confirm = edtConfirmPassword.text.toString()
            if (pass.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
            } else if (pass != confirm) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
            } else {
                val intent = Intent(this, ConfirmActivity::class.java)
                intent.putExtra("email", email)
                intent.putExtra("code", code)
                intent.putExtra("password", pass)
                startActivity(intent)
            }
        }
    }
}