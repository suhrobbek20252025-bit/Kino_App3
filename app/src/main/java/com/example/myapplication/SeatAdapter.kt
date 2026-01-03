package com.example.myapplication

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.databinding.ItemSeatBinding

class SeatAdapter(
    private val seats: List<Seat>,
    private val onSeatClick: (Seat) -> Unit
) : RecyclerView.Adapter<SeatAdapter.SeatVH>() {

    inner class SeatVH(val binding: ItemSeatBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(seat: Seat) {
            when (seat.status) {
                SeatStatus.AVAILABLE -> binding.seatBtn.setBackgroundColor(Color.GRAY)
                SeatStatus.SELECTED -> binding.seatBtn.setBackgroundColor(Color.GREEN)
                SeatStatus.UNAVAILABLE -> binding.seatBtn.setBackgroundColor(Color.RED)
            }

            binding.seatBtn.text = "${seat.row}${seat.number}"

            binding.seatBtn.setOnClickListener {
                if (seat.status != SeatStatus.UNAVAILABLE) {
                    onSeatClick(seat)
                    notifyItemChanged(adapterPosition)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SeatVH {
        val binding = ItemSeatBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SeatVH(binding)
    }

    override fun onBindViewHolder(holder: SeatVH, position: Int) {
        holder.bind(seats[position])
    }

    override fun getItemCount() = seats.size
}
