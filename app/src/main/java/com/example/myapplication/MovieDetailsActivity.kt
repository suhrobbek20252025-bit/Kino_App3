package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.databinding.ActivityMovieDetailsBinding

class MovieDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMovieDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMovieDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val title = intent.getStringExtra("title")
        val image = intent.getIntExtra("image",0)
        val rating = intent.getStringExtra("rating")
        val genre = intent.getStringExtra("genre")
        val summary = intent.getStringExtra("summary")

        binding.detailTitle.text = title
        binding.detailImage.setImageResource(image)
        binding.detailRating.text = "⭐ $rating"
        binding.detailGenre.text = genre
        binding.detailSummary.text = summary

        binding.btnBuy.setOnClickListener {
            val intent= Intent(this, MovieActivity::class.java)
            startActivity(intent)
        }


    }
}
