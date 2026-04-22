package com.jnetai.artportfolio.ui

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.jnetai.artportfolio.ArtApp
import com.jnetai.artportfolio.R
import com.jnetai.artportfolio.data.Artwork
import com.jnetai.artportfolio.databinding.ActivityMainBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ArtworkAdapter
    private val app get() = application as ArtApp

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = "ArtPortfolio"

        adapter = ArtworkAdapter { artwork -> openDetail(artwork) }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        lifecycleScope.launch {
            app.database.dao().getAllArtworks().collectLatest { artworks ->
                adapter.submitList(artworks)
                binding.emptyView.visibility = if (artworks.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
            }
        }

        binding.fab.setOnClickListener { startActivity(Intent(this, AddArtworkActivity::class.java)) }
    }

    private fun openDetail(artwork: Artwork) {
        startActivity(Intent(this, ArtworkDetailActivity::class.java).putExtra("id", artwork.id))
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
        R.id.action_sales -> { startActivity(Intent(this, SalesActivity::class.java)); true }
        R.id.action_exhibitions -> { startActivity(Intent(this, ExhibitionsActivity::class.java)); true }
        R.id.action_about -> { startActivity(Intent(this, AboutActivity::class.java)); true }
        else -> super.onOptionsItemSelected(item)
    }
}