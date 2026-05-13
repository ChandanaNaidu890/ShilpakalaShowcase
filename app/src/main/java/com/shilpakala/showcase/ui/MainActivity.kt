package com.shilpakala.showcase.ui

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.shilpakala.showcase.MockData
import com.shilpakala.showcase.R
import com.shilpakala.showcase.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var portfolioAdapter: PortfolioAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
        setupBottomNavigation()
    }

    private fun setupRecyclerView() {
        portfolioAdapter = PortfolioAdapter(MockData.getAll())
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = portfolioAdapter
        }
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_portfolio -> {
                    binding.recyclerView.visibility = View.VISIBLE
                    binding.storyScrollView.visibility = View.GONE
                    binding.infoScrollView.visibility = View.GONE
                    binding.toolbar.title = getString(R.string.portfolio)
                    true
                }
                R.id.nav_heritage -> {
                    binding.recyclerView.visibility = View.GONE
                    binding.storyScrollView.visibility = View.VISIBLE
                    binding.infoScrollView.visibility = View.GONE
                    binding.toolbar.title = getString(R.string.heritage)
                    true
                }
                R.id.nav_info -> {
                    binding.recyclerView.visibility = View.GONE
                    binding.storyScrollView.visibility = View.GONE
                    binding.infoScrollView.visibility = View.VISIBLE
                    binding.toolbar.title = getString(R.string.info)
                    true
                }
                else -> false
            }
        }
        binding.bottomNavigation.selectedItemId = R.id.nav_portfolio
    }
}
