package com.shilpakala.showcase.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.shilpakala.showcase.databinding.ItemTimelineBinding

class TimelineAdapter(private val imageResIds: List<Int>) : RecyclerView.Adapter<TimelineAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemTimelineBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTimelineBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Glide.with(holder.itemView.context)
            .load(imageResIds[position])
            .into(holder.binding.timelineImage)
    }

    override fun getItemCount() = imageResIds.size
}
