package com.jnetai.artportfolio.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.jnetai.artportfolio.BuildConfig
import com.jnetai.artportfolio.databinding.ActivityAboutBinding
import org.json.JSONObject
import java.net.URL

class AboutActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "About"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.versionText.text = "Version ${BuildConfig.VERSION_NAME}"
        binding.appNameText.text = "ArtPortfolio"

        binding.updateButton.setOnClickListener { checkForUpdates() }
        binding.shareButton.setOnClickListener {
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Check out ArtPortfolio! https://github.com/jnetai-clawbot/ArtPortfolio")
            }
            startActivity(Intent.createChooser(shareIntent, "Share"))
        }
    }

    private fun checkForUpdates() {
        binding.updateStatus.text = "Checking..."
        Thread {
            try {
                val json = URL("https://api.github.com/repos/jnetai-clawbot/ArtPortfolio/releases/latest").readText()
                val latest = JSONObject(json).optString("tag_name", "v0.0.0")
                val current = "v${BuildConfig.VERSION_NAME}"
                runOnUiThread {
                    if (latest != current) {
                        binding.updateStatus.text = "Update available: $latest"
                        val url = JSONObject(json).optString("html_url", "")
                        if (url.isNotEmpty()) startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                    } else {
                        binding.updateStatus.text = "You're up to date!"
                    }
                }
            } catch (e: Exception) {
                runOnUiThread { binding.updateStatus.text = "Check failed: ${e.message}" }
            }
        }.start()
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}