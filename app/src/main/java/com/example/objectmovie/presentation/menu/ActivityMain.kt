package com.example.objectmovie.presentation.menu

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.objectmovie.presentation.reservation.list.ActivityReservationList
import com.example.objectmovie.databinding.ActivityMainBinding
import com.example.objectmovie.presentation.reservation.reserve.ActivityReserve
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ActivityMain : AppCompatActivity() {
    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.reserveButton.setOnClickListener {
            val intent = Intent(this, ActivityReserve::class.java)
            startActivity(intent)
        }
        binding.reservationListButton.setOnClickListener {
            val intent = Intent(this, ActivityReservationList::class.java)
            startActivity(intent)
        }
    }
}