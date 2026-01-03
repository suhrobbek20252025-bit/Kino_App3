package com.example.myapplication

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import com.example.myapplication.databinding.ActivitySeatSelectionBinding

class SeatSelectionActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySeatSelectionBinding
    private val seats = mutableListOf<Seat>()
    private val selectedSeats = mutableListOf<Seat>()
    private val seatPrice = 10

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySeatSelectionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        generateSeats()
        val adapter = SeatAdapter(seats) { seat -> onSeatClicked(seat) }

        binding.seatRecycler.layoutManager = GridLayoutManager(this, 8)
        binding.seatRecycler.adapter = adapter

        binding.btnConfirm.setOnClickListener {
            Toast.makeText(this, "Seats booked: ${selectedSeats.size}, Total: \$${selectedSeats.size * seatPrice}", Toast.LENGTH_LONG).show()
        }

        updatePrice()
    }

    private fun generateSeats() {
        for (row in 1..5) {
            for (num in 1..8) {
                val status = if ((1..5).random() == 1) SeatStatus.UNAVAILABLE else SeatStatus.AVAILABLE
                seats.add(Seat(row, num, status))
            }
        }
    }

    private fun onSeatClicked(seat: Seat) {
        if (seat.status == SeatStatus.AVAILABLE) {
            seat.status = SeatStatus.SELECTED
            selectedSeats.add(seat)
        } else if (seat.status == SeatStatus.SELECTED) {
            seat.status = SeatStatus.AVAILABLE
            selectedSeats.remove(seat)
        }
        updatePrice()
    }

    private fun updatePrice() {
        val total = selectedSeats.size * seatPrice
        binding.totalPrice.text = "Total: \$$total"
    }
}
