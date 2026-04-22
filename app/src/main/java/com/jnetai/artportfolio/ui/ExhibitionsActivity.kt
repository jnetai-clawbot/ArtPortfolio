package com.jnetai.artportfolio.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.jnetai.artportfolio.ArtApp
import androidx.recyclerview.widget.DiffUtil
import com.jnetai.artportfolio.data.Exhibition
import com.jnetai.artportfolio.databinding.ActivityExhibitionsBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class ExhibitionsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityExhibitionsBinding
    private val app get() = application as ArtApp

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityExhibitionsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Exhibitions"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val adapter = ExhibitionAdapter()
        binding.exhibitionsRecycler.layoutManager = LinearLayoutManager(this)
        binding.exhibitionsRecycler.adapter = adapter

        lifecycleScope.launch {
            app.database.dao().getAllExhibitions().collectLatest { exhibitions ->
                adapter.submitList(exhibitions)
                binding.emptyView.visibility = if (exhibitions.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
            }
        }
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}

class ExhibitionAdapter : androidx.recyclerview.widget.ListAdapter<Exhibition, ExhibitionAdapter.VH>(object : DiffUtil.ItemCallback<Exhibition>() {
    override fun areItemsTheSame(a: Exhibition, b: Exhibition) = a.id == b.id
    override fun areContentsTheSame(a: Exhibition, b: Exhibition) = a == b
}) {
    inner class VH(val binding: com.jnetai.artportfolio.databinding.ItemExhibitionBinding) : androidx.recyclerview.widget.RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int) =
        VH(com.jnetai.artportfolio.databinding.ItemExhibitionBinding.inflate(android.view.LayoutInflater.from(parent.context), parent, false))
    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = currentList[position]
        holder.binding.nameText.text = item.name
        holder.binding.locationText.text = item.location
        holder.binding.dateText.text = "${item.startDate} - ${item.endDate ?: "Ongoing"}"
    }
}