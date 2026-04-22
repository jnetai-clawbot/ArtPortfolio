package com.jnetai.artportfolio.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.jnetai.artportfolio.ArtApp
import com.jnetai.artportfolio.databinding.ActivityArtworkDetailBinding
import kotlinx.coroutines.launch

class ArtworkDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityArtworkDetailBinding
    private val app get() = application as ArtApp

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityArtworkDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val artworkId = intent.getLongExtra("id", -1)
        if (artworkId == -1L) { finish(); return }

        lifecycleScope.launch {
            val artwork = app.database.dao().getArtwork(artworkId)
            binding.titleText.text = artwork.title
            binding.mediumText.text = "Medium: ${artwork.medium}"
            binding.dimensionsText.text = artwork.dimensions
            binding.descText.text = artwork.description
            binding.priceText.text = if (artwork.price.isNotEmpty()) "Price: ${artwork.price}" else ""
            binding.statusText.text = artwork.status.uppercase()
            binding.collectionText.text = if (artwork.collection.isNotEmpty()) "Collection: ${artwork.collection}" else ""
            binding.dateText.text = "Created: ${artwork.dateCreated}"

            val color = when (artwork.status) { "sold" -> 0xFFFF9800; "exhibition" -> 0xFF2196F3; "commission" -> 0xFF9C27B0; else -> 0xFF4CAF50 }
            binding.statusText.setTextColor(color.toInt())
        }

        binding.deleteButton.setOnClickListener {
            lifecycleScope.launch {
                val artwork = app.database.dao().getArtwork(artworkId)
                app.database.dao().deleteArtwork(artwork)
                finish()
            }
        }

        binding.exportButton.setOnClickListener {
            lifecycleScope.launch {
                val artwork = app.database.dao().getArtwork(artworkId)
                val gson = com.google.gson.Gson()
                val json = gson.toJson(artwork)
                try {
                    val file = java.io.File(getExternalFilesDir(null), "artwork_${artwork.id}.json")
                    file.writeText(json)
                    Toast.makeText(this@ArtworkDetailActivity, "Exported to ${file.absolutePath}", Toast.LENGTH_LONG).show()
                } catch (e: Exception) {
                    Toast.makeText(this@ArtworkDetailActivity, "Export failed", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}