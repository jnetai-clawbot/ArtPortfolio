package com.jnetai.artportfolio.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.jnetai.artportfolio.ArtApp
import androidx.recyclerview.widget.DiffUtil
import com.jnetai.artportfolio.data.Sale
import com.jnetai.artportfolio.databinding.ActivitySalesBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SalesActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySalesBinding
    private val app get() = application as ArtApp
    private lateinit var adapter: SaleAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySalesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "Sales Log"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        adapter = SaleAdapter()
        binding.salesRecycler.layoutManager = LinearLayoutManager(this)
        binding.salesRecycler.adapter = adapter

        lifecycleScope.launch {
            app.database.dao().getAllSales().collectLatest { sales ->
                adapter.submitList(sales)
                binding.emptyView.visibility = if (sales.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
            }
        }
    }
    override fun onSupportNavigateUp(): Boolean { finish(); return true }
}

class SaleAdapter : androidx.recyclerview.widget.ListAdapter<Sale, SaleAdapter.VH>(object : DiffUtil.ItemCallback<Sale>() {
    override fun areItemsTheSame(a: Sale, b: Sale) = a.id == b.id
    override fun areContentsTheSame(a: Sale, b: Sale) = a == b
}) {
    inner class VH(val binding: com.jnetai.artportfolio.databinding.ItemSaleBinding) : androidx.recyclerview.widget.RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: android.view.ViewGroup, viewType: Int) =
        VH(com.jnetai.artportfolio.databinding.ItemSaleBinding.inflate(android.view.LayoutInflater.from(parent.context), parent, false))
    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = currentList[position]
        holder.binding.buyerText.text = item.buyer
        holder.binding.priceText.text = item.price
        holder.binding.dateText.text = item.date.toString()
    }
}