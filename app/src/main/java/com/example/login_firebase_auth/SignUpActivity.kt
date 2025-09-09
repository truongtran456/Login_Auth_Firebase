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

class SignUpActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var signupEmail: EditText
    private lateinit var signupPassword: EditText
    private lateinit var signupButton: Button
    private lateinit var loginRedirectText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        // Init Firebase
        auth = FirebaseAuth.getInstance()

        // Ánh xạ View
        signupEmail = findViewById(R.id.signup_email)
        signupPassword = findViewById(R.id.signup_password)
        signupButton = findViewById(R.id.signup_button)
        loginRedirectText = findViewById(R.id.loginRedirectText)

        // Bấm nút Sign Up
        signupButton.setOnClickListener {
            val email = signupEmail.text.toString().trim()
            val password = signupPassword.text.toString().trim()

            when {
                email.isEmpty() -> {
                    signupEmail.error = "Email cannot be empty"
                }
                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    signupEmail.error = "Please enter a valid email"
                }
                password.isEmpty() -> {
                    signupPassword.error = "Password cannot be empty"
                }
                password.length < 6 -> {
                    signupPassword.error = "Password must be at least 6 characters"
                }
                else -> {
                    auth.createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                Toast.makeText(
                                    this@SignUpActivity,
                                    "Sign Up Successful",
                                    Toast.LENGTH_SHORT
                                ).show()
                                startActivity(Intent(this@SignUpActivity, LoginActivity::class.java))
                                finish()
                            } else {
                                Toast.makeText(
                                    this@SignUpActivity,
                                    "Sign Up Failed: ${task.exception?.message}",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                }
            }
        }

        // Bấm chuyển sang Login
        loginRedirectText.setOnClickListener {
            startActivity(Intent(this@SignUpActivity, LoginActivity::class.java))
            finish()
        }
    }
}
