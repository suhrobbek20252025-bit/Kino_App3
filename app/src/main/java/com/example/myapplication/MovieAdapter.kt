package com.example.myapplication

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemMovieBinding

class MovieAdapter(
    private val movies: List<Movie>,
    private val onItemClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieVH>() {

    inner class MovieVH(val binding: ItemMovieBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieVH {
        val binding = ItemMovieBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MovieVH(binding)
    }

    override fun onBindViewHolder(holder: MovieVH, position: Int) {
        val movie = movies[position]
        holder.binding.movieImage.setImageResource(movie.image)
        holder.binding.movieTitle.text = movie.title
        holder.binding.movieRating.text = "⭐ ${movie.rating}"

        holder.binding.root.setOnClickListener {
            onItemClick(movie)
        }
    }

    override fun getItemCount() = movies.size
}
