package com.jnetai.artportfolio.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.jnetai.artportfolio.ArtApp
import com.jnetai.artportfolio.data.Artwork
import com.jnetai.artportfolio.databinding.ActivityAddArtworkBinding
import kotlinx.coroutines.launch
import java.time.LocalDate

class AddArtworkActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddArtworkBinding
    private val app get() = application as ArtApp

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddArtworkBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Add Artwork"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val statuses = listOf("available", "sold", "exhibition", "commission")
        binding.statusSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, statuses)

        binding.saveButton.setOnClickListener {
            val title = binding.titleEditText.text.toString().trim()
            val medium = binding.mediumEditText.text.toString().trim()
            val dimensions = binding.dimensionsEditText.text.toString().trim()
            val desc = binding.descEditText.text.toString().trim()
            val price = binding.priceEditText.text.toString().trim()
            val collection = binding.collectionEditText.text.toString().trim()
            val status = binding.statusSpinner.selectedItem.toString()

            if (title.isBlank()) { Toast.makeText(this, "Title required", Toast.LENGTH_SHORT).show(); return@setOnClickListener }

            lifecycleScope.launch {
                app.database.dao().insertArtwork(Artwork(
                    title = title, medium = medium, dimensions = dimensions,
                    description = desc, price = price, collection = collection,
                    status = status, dateCreated = LocalDate.now()
                ))
                finish()
            }
        }
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}