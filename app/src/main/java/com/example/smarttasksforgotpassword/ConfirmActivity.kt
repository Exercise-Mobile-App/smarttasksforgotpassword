package com.example.smarttasksforgotpassword

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ConfirmActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirm)

        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtCode = findViewById<EditText>(R.id.edtCode)
        val edtPassword = findViewById<EditText>(R.id.edtPassword)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        val email = intent.getStringExtra("email")
        val code = intent.getStringExtra("code")
        val password = intent.getStringExtra("password")

        edtEmail.setText(email)
        edtCode.setText(code)
        edtPassword.setText(password)

        btnBack.setOnClickListener {
            finish()
        }

        btnSubmit.setOnClickListener {
            Toast.makeText(this, "Password reset successfully!", Toast.LENGTH_SHORT).show()

            // TODO: Chuyển về màn hình Login
            finish()
        }
    }
}