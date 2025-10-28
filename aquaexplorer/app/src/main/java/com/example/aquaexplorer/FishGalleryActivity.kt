package com.example.aquaexplorer

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class FishGalleryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fish_gallery)

        supportActionBar?.hide()

        setupClickListeners()
    }

    private fun setupClickListeners() {
        findViewById<ImageButton>(R.id.btn_back_gallery).setOnClickListener {
            finish()
        }

        setupFishCard(R.id.card_clownfish, "Clownfish",
            "🐠", "Also known as anemonefish, these colorful fish live in a symbiotic relationship with sea anemones. They are immune to the anemone's stings and help keep them clean.")

        setupFishCard(R.id.card_blue_tang, "Blue Tang",
            "🐟", "These vibrant blue fish are also called surgeonfish due to the sharp spines on their tails. They're herbivores that help maintain coral reef health by eating algae.")

        setupFishCard(R.id.card_angelfish, "Angelfish",
            "🐠", "Known for their elegant, triangular shape and beautiful patterns. Marine angelfish are quite different from their freshwater cousins and come in stunning color varieties.")

        setupFishCard(R.id.card_seahorse, "Seahorse",
            "🐴", "These unique creatures are actually fish! Males carry and give birth to the babies. They're poor swimmers and rely on camouflage to avoid predators.")

        setupFishCard(R.id.card_sea_turtle, "Sea Turtle",
            "🐢", "Ancient mariners that have roamed the oceans for over 100 million years. They can live up to 100 years and travel thousands of miles during migration.")

        setupFishCard(R.id.card_shark, "Shark",
            "🦈", "Apex predators that play a crucial role in maintaining ocean ecosystem balance. Despite their fearsome reputation, most sharks are harmless to humans.")

        setupFishCard(R.id.card_jellyfish, "Jellyfish",
            "🪼", "These gelatinous creatures have existed for over 500 million years. They're 95% water and don't have brains, hearts, or blood, yet they're perfectly adapted to ocean life.")

        setupFishCard(R.id.card_octopus, "Octopus",
            "🐙", "Highly intelligent invertebrates with three hearts, blue blood, and the ability to change color and texture instantly. They're master escape artists and problem solvers.")

        findViewById<Button>(R.id.btn_back_to_home).setOnClickListener {
            startActivity(Intent(this, BookingActivity::class.java))
        }
    }

    private fun setupFishCard(cardId: Int, name: String, emoji: String, description: String) {
        findViewById<CardView>(cardId).setOnClickListener {
            showFishDetails(name, emoji, description)
        }
    }

    private fun showFishDetails(name: String, emoji: String, description: String) {
        AlertDialog.Builder(this)
            .setTitle("$emoji $name")
            .setMessage(description)
            .setPositiveButton("Learn More") { _, _ ->
                Toast.makeText(this, "Visit our aquarium to see $name up close! 🐟", Toast.LENGTH_LONG).show()
            }
            .setNegativeButton("Close") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }
}