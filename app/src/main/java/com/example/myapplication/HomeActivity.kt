package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.core.widget.addTextChangedListener
import androidx.recyclerview.widget.GridLayoutManager
import com.example.myapplication.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val bannerList = listOf(
            R.drawable.wide4,
            R.drawable.wide3,
            R.drawable.wide1,
            R.drawable.wide
        )
        val bannerAdapter = BannerAdapter(bannerList)
        binding.bannerViewPager.adapter = bannerAdapter

        val handler = Handler(Looper.getMainLooper())
        var currentPos = 0
        handler.postDelayed(object : Runnable {
            override fun run() {
                if (bannerAdapter.itemCount > 0) {
                    currentPos = (currentPos + 1) % bannerAdapter.itemCount
                    binding.bannerViewPager.currentItem = currentPos
                }
                handler.postDelayed(this, 3000)
            }
        }, 3000)

        val adapter = MovieAdapter(MovieData.movies) { movie ->
            val intent = Intent(this, MovieDetailsActivity::class.java)
            intent.putExtra("title", movie.title)
            intent.putExtra("image", movie.image)
            intent.putExtra("rating", movie.rating)
            intent.putExtra("genre", movie.genre)
            intent.putExtra("summary", movie.summary)
            startActivity(intent)
        }
        binding.movieRecycler.layoutManager = GridLayoutManager(this, 2)
        binding.movieRecycler.adapter = adapter


        binding.searchEdit.addTextChangedListener { text ->
            val filtered = MovieData.movies.filter {
                it.title.lowercase().contains(text.toString().lowercase())
            }
            binding.movieRecycler.adapter = MovieAdapter(filtered) { movie ->
                val intent = Intent(this, MovieDetailsActivity::class.java)
                intent.putExtra("title", movie.title)
                intent.putExtra("image", movie.image)
                intent.putExtra("rating", movie.rating)
                intent.putExtra("genre", movie.genre)
                intent.putExtra("summary", movie.summary)
                startActivity(intent)
            }
        }
    }
}
