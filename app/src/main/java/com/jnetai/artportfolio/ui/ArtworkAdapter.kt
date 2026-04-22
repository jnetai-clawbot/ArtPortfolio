package com.jnetai.artportfolio.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.jnetai.artportfolio.data.Artwork
import com.jnetai.artportfolio.databinding.ItemArtworkBinding

class ArtworkAdapter(private val onClick: (Artwork) -> Unit) :
    ListAdapter<Artwork, ArtworkAdapter.VH>(Diff) {
    object Diff : DiffUtil.ItemCallback<Artwork>() {
        override fun areItemsTheSame(a: Artwork, b: Artwork) = a.id == b.id
        override fun areContentsTheSame(a: Artwork, b: Artwork) = a == b
    }
    inner class VH(val binding: ItemArtworkBinding) : RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemArtworkBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = currentList[position]
        holder.binding.titleText.text = item.title
        holder.binding.mediumText.text = item.medium
        holder.binding.statusText.text = item.status.uppercase()
        holder.binding.collectionText.text = item.collection
        val color = when (item.status) { "sold" -> 0xFFFF9800; "exhibition" -> 0xFF2196F3; "commission" -> 0xFF9C27B0; else -> 0xFF4CAF50 }
        holder.binding.statusText.setTextColor(color.toInt())
        holder.binding.root.setOnClickListener { onClick(item) }
    }
}