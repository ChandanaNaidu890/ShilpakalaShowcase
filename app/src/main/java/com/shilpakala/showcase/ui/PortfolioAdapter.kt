package com.shilpakala.showcase.ui

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.shilpakala.showcase.R
import com.shilpakala.showcase.Sculpture
import com.shilpakala.showcase.databinding.ItemSculptureBinding

class PortfolioAdapter(private val sculptures: List<Sculpture>) : RecyclerView.Adapter<PortfolioAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemSculptureBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSculptureBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val sculpture = sculptures[position]
        
        holder.binding.sculptureTitle.text = sculpture.title
        holder.binding.sculptureArtist.text = holder.itemView.context.getString(R.string.artist, sculpture.artistName)
        
        // Glide for efficient image loading with caching
        Glide.with(holder.itemView.context)
            .load(sculpture.mainImageRes)
            .transition(DrawableTransitionOptions.withCrossFade())
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(holder.binding.sculptureImage)
            
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java).apply {
                putExtra(DetailActivity.EXTRA_SCULPTURE, sculpture)
            }
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = sculptures.size
}
