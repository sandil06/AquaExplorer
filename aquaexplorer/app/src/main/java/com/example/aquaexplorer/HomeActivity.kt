package com.example.aquaexplorer

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        supportActionBar?.hide()

        setupClickListeners()
    }

    private fun setupClickListeners() {
        findViewById<CardView>(R.id.card_fish_gallery).setOnClickListener {
            startActivity(Intent(this, FishGalleryActivity::class.java))
        }

        findViewById<CardView>(R.id.card_booking).setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }

        findViewById<Button>(R.id.btn_explore_gallery).setOnClickListener {
            startActivity(Intent(this, FishGalleryActivity::class.java))
        }

        findViewById<Button>(R.id.btn_book_now).setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }
    }
}