package com.example.aquaexplorer

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import java.text.SimpleDateFormat
import java.util.*

class BookingActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var btnSelectDate: Button
    private lateinit var tvAdultsCount: TextView
    private lateinit var tvChildrenCount: TextView
    private lateinit var tvTotalAmount: TextView

    private lateinit var cardBasic: CardView
    private lateinit var cardPremium: CardView

    private var adultsCount = 1
    private var childrenCount = 0
    private var selectedExperience = "basic"
    private var selectedDate = ""
    private val basicPrice = 25
    private val premiumPrice = 45

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking)

        supportActionBar?.hide()

        initializeViews()
        setupClickListeners()
        updateTotalAmount()
    }

    private fun initializeViews() {
        etName = findViewById(R.id.et_name)
        etEmail = findViewById(R.id.et_email)
        etPhone = findViewById(R.id.et_phone)
        btnSelectDate = findViewById(R.id.btn_select_date)

        tvAdultsCount = findViewById(R.id.tv_adults_count)
        tvChildrenCount = findViewById(R.id.tv_children_count)
        tvTotalAmount = findViewById(R.id.tv_total_amount)

        cardBasic = findViewById(R.id.card_experience_basic)
        cardPremium = findViewById(R.id.card_experience_premium)

        selectExperience("basic")
    }

    private fun setupClickListeners() {
        findViewById<ImageButton>(R.id.btn_back).setOnClickListener {
            finish()
        }

        cardBasic.setOnClickListener {
            selectExperience("basic")
            updateTotalAmount()
        }

        cardPremium.setOnClickListener {
            selectExperience("premium")
            updateTotalAmount()
        }

        btnSelectDate.setOnClickListener {
            showDatePicker()
        }

        findViewById<Button>(R.id.btn_adults_minus).setOnClickListener {
            if (adultsCount > 1) {
                adultsCount--
                tvAdultsCount.text = adultsCount.toString()
                updateTotalAmount()
            }
        }

        findViewById<Button>(R.id.btn_adults_plus).setOnClickListener {
            if (adultsCount < 10) {
                adultsCount++
                tvAdultsCount.text = adultsCount.toString()
                updateTotalAmount()
            }
        }

        findViewById<Button>(R.id.btn_children_minus).setOnClickListener {
            if (childrenCount > 0) {
                childrenCount--
                tvChildrenCount.text = childrenCount.toString()
                updateTotalAmount()
            }
        }

        findViewById<Button>(R.id.btn_children_plus).setOnClickListener {
            if (childrenCount < 10) {
                childrenCount++
                tvChildrenCount.text = childrenCount.toString()
                updateTotalAmount()
            }
        }

        findViewById<Button>(R.id.btn_confirm_booking).setOnClickListener {
            validateAndConfirmBooking()
        }
    }

    private fun selectExperience(experience: String) {
        selectedExperience = experience

        when (experience) {
            "basic" -> {
                cardBasic.cardElevation = 8f
                cardPremium.cardElevation = 4f
            }
            "premium" -> {
                cardBasic.cardElevation = 4f
                cardPremium.cardElevation = 8f
            }
        }
    }

    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val datePickerDialog = DatePickerDialog(
            this,
            { _, year, month, dayOfMonth ->
                val selectedCalendar = Calendar.getInstance()
                selectedCalendar.set(year, month, dayOfMonth)
                val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                selectedDate = dateFormat.format(selectedCalendar.time)
                btnSelectDate.text = selectedDate
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        datePickerDialog.datePicker.minDate = calendar.timeInMillis
        datePickerDialog.show()
    }

    private fun updateTotalAmount() {
        val basePrice = if (selectedExperience == "basic") basicPrice else premiumPrice
        val childPrice = (basePrice * 0.5).toInt()

        val totalAmount = (adultsCount * basePrice) + (childrenCount * childPrice)
        tvTotalAmount.text = "$totalAmount"
    }

    private fun validateAndConfirmBooking() {
        val name = etName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()

        when {
            name.isEmpty() -> {
                etName.error = "Please enter your name"
                etName.requestFocus()
                return
            }
            email.isEmpty() -> {
                etEmail.error = "Please enter your email"
                etEmail.requestFocus()
                return
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                etEmail.error = "Please enter a valid email"
                etEmail.requestFocus()
                return
            }
            phone.isEmpty() -> {
                etPhone.error = "Please enter your phone number"
                etPhone.requestFocus()
                return
            }
            selectedDate.isEmpty() -> {
                Toast.makeText(this, "Please select a visit date", Toast.LENGTH_SHORT).show()
                return
            }
            else -> {
                // ✅ Pass email into confirmation dialog
                showBookingConfirmation(email)
            }
        }
    }

    private fun showBookingConfirmation(email: String) {
        val experienceType = if (selectedExperience == "basic") "Basic Tour" else "Premium Experience"

        val message = """
            Booking Confirmed! 🎉
            
            Experience: $experienceType
            Date: $selectedDate
            Visitors: $adultsCount Adults, $childrenCount Children
            Total Amount: ${tvTotalAmount.text}
            
            Thank you for booking with AquaExplorer!
            A confirmation email will be sent to $email.
        """.trimIndent()

        AlertDialog.Builder(this)
            .setTitle("Booking Confirmed")
            .setMessage(message)
            .setPositiveButton("OK") { _, _ ->
                finish()
            }
            .setCancelable(false)
            .show()
    }
}
