package com.example.smarttasksforgotpassword

import android.content.Intent
import android.os.Bundle
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class VerifyCodeActivity : AppCompatActivity() {

    private lateinit var edtCode1: EditText
    private lateinit var edtCode2: EditText
    private lateinit var edtCode3: EditText
    private lateinit var edtCode4: EditText
    private lateinit var edtCode5: EditText
    private lateinit var edtCode6: EditText

    private lateinit var btnNext: Button
    private var correctCode: String? = null
    private var email: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_verify_code)

        // 1. Tìm View
        btnNext = findViewById(R.id.btnNext)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        edtCode1 = findViewById(R.id.edtCode1)
        edtCode2 = findViewById(R.id.edtCode2)
        edtCode3 = findViewById(R.id.edtCode3)
        edtCode4 = findViewById(R.id.edtCode4)
        edtCode5 = findViewById(R.id.edtCode5)
        edtCode6 = findViewById(R.id.edtCode6)

        // 2. Lấy dữ liệu
        email = intent.getStringExtra("email")
        correctCode = intent.getStringExtra("code")

        // 3. Cài đặt Listener
        setupKeyListeners() // Giữ logic lùi ô khi xóa
        setupEditorActionListeners() // Logic mới: Nhấn Enter để nhảy ô

        // 4. Xử lý nút
        btnBack.setOnClickListener {
            finish()
        }

        btnNext.setOnClickListener {
            verifyAndProceed() // Gọi hàm xử lý chung
        }
    }

    /**
     * Hàm xử lý chung cho nút Next và khi nhấn "Done" ở ô thứ 6
     */
    private fun verifyAndProceed() {
        val enteredCode = edtCode1.text.toString() +
                edtCode2.text.toString() +
                edtCode3.text.toString() +
                edtCode4.text.toString() +
                edtCode5.text.toString() +
                edtCode6.text.toString()

        if (enteredCode.length < 6) {
            Toast.makeText(this, "Please enter the full 6-digit code", Toast.LENGTH_SHORT).show()
        } else if (enteredCode == correctCode) {
            val intent = Intent(this, ResetPasswordActivity::class.java)
            intent.putExtra("email", email)
            intent.putExtra("code", correctCode)
            startActivity(intent)
            finish()
        } else {
            Toast.makeText(this, "Incorrect code!", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Cài đặt logic lùi ô khi nhấn nút Xóa
     */
    private fun setupKeyListeners() {
        edtCode2.setOnKeyListener(GenericKeyListener(edtCode2, edtCode1))
        edtCode3.setOnKeyListener(GenericKeyListener(edtCode3, edtCode2))
        edtCode4.setOnKeyListener(GenericKeyListener(edtCode4, edtCode3))
        edtCode5.setOnKeyListener(GenericKeyListener(edtCode5, edtCode4))
        edtCode6.setOnKeyListener(GenericKeyListener(edtCode6, edtCode5))
    }

    /**
     * Cài đặt logic nhảy ô khi nhấn nút "Next" hoặc "Done" trên bàn phím
     */
    private fun setupEditorActionListeners() {
        // Hàm lambda trả về 'true' để báo rằng chúng ta đã xử lý sự kiện

        edtCode1.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                edtCode2.requestFocus()
                true
            } else false
        }

        edtCode2.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                edtCode3.requestFocus()
                true
            } else false
        }

        edtCode3.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                edtCode4.requestFocus()
                true
            } else false
        }

        edtCode4.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                edtCode5.requestFocus()
                true
            } else false
        }

        edtCode5.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_NEXT) {
                edtCode6.requestFocus()
                true
            } else false
        }

        // Ô cuối cùng, nhấn "Done" sẽ thực hiện hành động
        edtCode6.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                verifyAndProceed() // Gọi hàm xử lý
                true
            } else false
        }
    }

    // Class KeyListener dùng chung (để lùi ô)
    inner class GenericKeyListener(private val currentView: EditText, private val previousView: EditText?) : View.OnKeyListener {
        override fun onKey(v: View?, keyCode: Int, event: KeyEvent?): Boolean {
            if (keyCode == KeyEvent.KEYCODE_DEL && event?.action == KeyEvent.ACTION_DOWN) {
                if (currentView.text.isEmpty()) {
                    previousView?.requestFocus()
                    previousView?.setSelection(previousView.text.length)
                }
            }
            return false
        }
    }

    // (Đã xóa inner class GenericTextWatcher)
}