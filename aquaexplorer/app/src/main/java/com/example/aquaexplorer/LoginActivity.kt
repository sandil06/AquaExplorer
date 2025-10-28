package com.example.aquaexplorer

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText
    private lateinit var cbRememberMe: CheckBox
    private lateinit var btnSignIn: Button
    private lateinit var btnGoogleSignIn: Button
    private lateinit var btnFacebookSignIn: Button
    private lateinit var tvForgotPassword: TextView
    private lateinit var tvSignUp: TextView
    private lateinit var btnSkipLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        supportActionBar?.hide()

        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        etEmail = findViewById(R.id.et_login_email)
        etPassword = findViewById(R.id.et_login_password)
        cbRememberMe = findViewById(R.id.cb_remember_me)
        btnSignIn = findViewById(R.id.btn_sign_in)
        btnGoogleSignIn = findViewById(R.id.btn_google_sign_in)
        btnFacebookSignIn = findViewById(R.id.btn_facebook_sign_in)
        tvForgotPassword = findViewById(R.id.tv_forgot_password)
        tvSignUp = findViewById(R.id.tv_sign_up)
        btnSkipLogin = findViewById(R.id.btn_skip_login)
    }

    private fun setupClickListeners() {
        btnSignIn.setOnClickListener {
            handleEmailSignIn()
        }

        btnGoogleSignIn.setOnClickListener {
            handleGoogleSignIn()
        }

        btnFacebookSignIn.setOnClickListener {
            handleFacebookSignIn()
        }

        tvForgotPassword.setOnClickListener {
            showForgotPasswordDialog()
        }

        tvSignUp.setOnClickListener {
            showSignUpDialog()
        }

        btnSkipLogin.setOnClickListener {
            navigateToHome()
        }
    }

    private fun handleEmailSignIn() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        when {
            email.isEmpty() -> {
                etEmail.error = getString(R.string.please_enter_email)
                etEmail.requestFocus()
                return
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                etEmail.error = getString(R.string.invalid_email)
                etEmail.requestFocus()
                return
            }
            password.isEmpty() -> {
                etPassword.error = getString(R.string.please_enter_password)
                etPassword.requestFocus()
                return
            }
            password.length < 6 -> {
                etPassword.error = getString(R.string.password_too_short)
                etPassword.requestFocus()
                return
            }
            else -> {
                performSignIn(email, password)
            }
        }
    }

    private fun performSignIn(email: String, password: String) {
        btnSignIn.text = getString(R.string.signing_in)
        btnSignIn.isEnabled = false

        Handler(Looper.getMainLooper()).postDelayed({
            if (isValidCredentials(email, password)) {
                showSuccessDialog("Welcome back! 🌊", email)
            } else {
                showErrorDialog("Invalid credentials. Please try again.")
                btnSignIn.text = getString(R.string.sign_in)
                btnSignIn.isEnabled = true
            }
        }, 1500)
    }

    private fun isValidCredentials(email: String, password: String): Boolean {
        val validCredentials = mapOf(
            "user@aquaexplorer.com" to "password123",
            "admin@aquaexplorer.com" to "admin123",
            "demo@aquaexplorer.com" to "demo123"
        )
        return validCredentials[email] == password
    }

    private fun handleGoogleSignIn() {
        showLoadingDialog("Signing in with Google...")

        Handler(Looper.getMainLooper()).postDelayed({
            showSuccessDialog("Welcome! 🌊", "google.user@gmail.com")
        }, 2000)
    }

    private fun handleFacebookSignIn() {
        showLoadingDialog("Signing in with Facebook...")

        Handler(Looper.getMainLooper()).postDelayed({
            showSuccessDialog("Welcome! 🌊", "facebook.user@facebook.com")
        }, 2000)
    }

    private fun showSuccessDialog(title: String, email: String) {
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage("Successfully signed in as:\n$email\n\nExplore the amazing world of marine life!")
            .setPositiveButton("Continue") { _, _ ->
                navigateToHome()
            }
            .setCancelable(false)
            .show()
    }

    private fun showErrorDialog(message: String) {
        AlertDialog.Builder(this)
            .setTitle("Sign In Failed")
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    private fun showLoadingDialog(message: String) {
        val dialog = AlertDialog.Builder(this)
            .setTitle("Please Wait")
            .setMessage(message)
            .setCancelable(false)
            .create()

        dialog.show()

        Handler(Looper.getMainLooper()).postDelayed({
            dialog.dismiss()
        }, 2000)
    }

    private fun showForgotPasswordDialog() {
        val input = EditText(this)
        input.hint = "Enter your email address"
        input.inputType = android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS

        AlertDialog.Builder(this)
            .setTitle("Reset Password")
            .setMessage("Enter your email address to receive password reset instructions:")
            .setView(input)
            .setPositiveButton("Send Reset Link") { _, _ ->
                val email = input.text.toString().trim()
                if (email.isNotEmpty() && android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    Toast.makeText(this, "Password reset link sent to $email", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel") { dialog, _ ->
                dialog.cancel()
            }
            .show()
    }

    private fun showSignUpDialog() {
        AlertDialog.Builder(this)
            .setTitle("Create Account")
            .setMessage(
                "Join AquaExplorer and start your marine adventure!\n\n" +
                        "• Personalized recommendations\n" +
                        "• Exclusive member discounts\n" +
                        "• Save favorite marine species\n" +
                        "• Booking history and preferences"
            )
            .setPositiveButton("Sign Up") { _, _ ->
                Toast.makeText(this, "Sign up feature coming soon! 🚀", Toast.LENGTH_LONG).show()
            }
            .setNegativeButton("Maybe Later") { dialog, _ ->
                dialog.dismiss()
            }
            .setNeutralButton("Continue as Guest") { _, _ ->
                navigateToHome()
            }
            .show()
    }

    private fun navigateToHome() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
        finish()
    }

    override fun onBackPressed() {
        AlertDialog.Builder(this)
            .setTitle("Exit App?")
            .setMessage("Are you sure you want to exit AquaExplorer?")
            .setPositiveButton("Exit") { _, _ ->
                super.onBackPressed()
                finishAffinity()
            }
            .setNegativeButton("Stay") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
}
