package com.shilpakala.showcase.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.shilpakala.showcase.R
import com.shilpakala.showcase.Sculpture
import com.shilpakala.showcase.databinding.ActivityDetailBinding
import java.net.URLEncoder

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    companion object {
        const val EXTRA_SCULPTURE = "extra_sculpture"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val sculpture = intent.getSerializableExtra(EXTRA_SCULPTURE) as? Sculpture
        if (sculpture == null) {
            finish()
            return
        }

        setupUI(sculpture)
    }

    private fun setupUI(sculpture: Sculpture) {
        // We rely on the toolbar's back button or the system back button
        binding.toolbar.setNavigationOnClickListener { onBackPressed() }
        
        binding.collapsingToolbar.title = sculpture.title
        
        binding.detailTitle.text = sculpture.title
        binding.detailArtist.text = getString(R.string.artist, sculpture.artistName)
        binding.detailDescription.text = sculpture.description

        // Load Main Image
        Glide.with(this)
            .load(sculpture.mainImageRes)
            .into(binding.detailImageView)

        // Setup Timeline
        if (sculpture.timelineImageRes.isNotEmpty()) {
            binding.timelineRecyclerView.apply {
                layoutManager = LinearLayoutManager(this@DetailActivity)
                adapter = TimelineAdapter(sculpture.timelineImageRes)
            }
        } else {
            // Hide timeline if no images
            binding.timelineRecyclerView.visibility = android.view.View.GONE
        }

        // WhatsApp Inquiry
        binding.fabEnquire.setOnClickListener {
            sendWhatsAppInquiry(sculpture)
        }
    }

    private fun sendWhatsAppInquiry(sculpture: Sculpture) {
        val phoneNumber = "+910000000000" // Placeholder phone number
        val message = "Hello, I am inquiring about Product ID: ${sculpture.id} - ${sculpture.title}"
        val encodedMessage = URLEncoder.encode(message, "UTF-8")
        
        try {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("https://api.whatsapp.com/send?phone=$phoneNumber&text=$encodedMessage")
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
        }
    }
}
