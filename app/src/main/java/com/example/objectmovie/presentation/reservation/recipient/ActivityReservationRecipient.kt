package com.example.objectmovie.presentation.reservation.recipient

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.objectmovie.databinding.ActivityReservationRecipientBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ActivityReservationRecipient : AppCompatActivity() {

    private val reservationId: Long by lazy {
        intent?.getLongExtra("reservationId", -1L) ?: -1L
    }

    private val binding by lazy {
        ActivityReservationRecipientBinding.inflate(layoutInflater)
    }

    private val viewModel: ViewModelReservationRecipient by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 예약 ID 유효성 검사 후 로딩
        if (reservationId != -1L) {
            viewModel.getReservationItem(reservationId)
        }

        observeReservation()
    }

    private fun observeReservation() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.reservation.collect { reservation ->
                    reservation?.let {
                        binding.customerTypeTextView.text = it.customer.type.name
                        binding.movieTitleTextView.text = it.screening.movie.title
                        binding.seatClassTextView.text = it.seatClass?.name
                        binding.snackTextView.text =
                            it.snacks?.joinToString(", ") { snack -> snack.name }
                        binding.totalPriceTextView.text = it.fee.toString()
                    }
                }
            }
        }
    }
}