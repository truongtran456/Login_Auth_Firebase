package com.example.login_firebase_auth

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var loginEmail: EditText
    private lateinit var loginPassword: EditText
    private lateinit var signupRedirectText: TextView
    private lateinit var loginButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Khởi tạo FirebaseAuth
        auth = FirebaseAuth.getInstance()

        // Ánh xạ view
        loginEmail = findViewById(R.id.login_email)
        loginPassword = findViewById(R.id.login_password)
        loginButton = findViewById(R.id.login_button)
        signupRedirectText = findViewById(R.id.signupRedirectText)

        // Bắt sự kiện click Login
        loginButton.setOnClickListener {
            val email = loginEmail.text.toString().trim()
            val pass = loginPassword.text.toString().trim()

            // Kiểm tra đầu vào
            when {
                email.isEmpty() -> {
                    loginEmail.error = "Email cannot be empty"
                }
                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    loginEmail.error = "Please enter a valid email"
                }
                pass.isEmpty() -> {
                    loginPassword.error = "Password cannot be empty"
                }
                else -> {
                    // Nếu hợp lệ → tiến hành login
                    auth.signInWithEmailAndPassword(email, pass)
                        .addOnSuccessListener {
                            Toast.makeText(
                                this@LoginActivity,
                                "Login Successful",
                                Toast.LENGTH_SHORT
                            ).show()
                            startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                            finish()
                        }
                        .addOnFailureListener {
                            Toast.makeText(
                                this@LoginActivity,
                                "Login Failed: ${it.message}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                }
            }
        }

        // Chuyển sang màn hình signup
        signupRedirectText.setOnClickListener {
            startActivity(Intent(this, SignUpActivity::class.java))
        }
    }
}
