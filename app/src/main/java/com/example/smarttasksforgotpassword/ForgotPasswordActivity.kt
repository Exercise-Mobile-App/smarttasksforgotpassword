package com.example.smarttasksforgotpassword

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class ForgotPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_forgot_password)

        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val btnNext = findViewById<Button>(R.id.btnNext)


        btnNext.setOnClickListener {
            val email = edtEmail.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show()
            } else {
                val code = (100000..999999).random().toString()

                Toast.makeText(this, "Verify Code: $code", Toast.LENGTH_LONG).show()

                val intent = Intent(this, VerifyCodeActivity::class.java)
                intent.putExtra("email", email)
                intent.putExtra("code", code)
                startActivity(intent)
            }
        }
    }
}