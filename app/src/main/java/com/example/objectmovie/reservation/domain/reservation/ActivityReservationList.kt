package com.example.objectmovie.reservation.domain.reservation

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.objectmovie.R
import com.example.objectmovie.presentation.reservation.list.ReservationListAdapter
import com.example.objectmovie.presentation.reservation.list.ViewModelReservationList
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class ActivityReservationList : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ReservationListAdapter
    private val viewModel: ViewModelReservationList by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reservation_list)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerReservation)
        adapter = ReservationListAdapter()

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        loadReservations()
    }
    /**
     * 예약 데이터 구독 & UI 반영
     *
     * - lifecycleScope + repeatOnLifecycle 사용 → STARTED 상태 이상일 때만 collect
     * - ViewModel에서 Flow로 제공하는 reservations를 collect
     * - collect된 데이터를 Adapter.submitList()로 전달하여 RecyclerView UI 갱신
     */
    private fun loadReservations() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.reservations.collect { reservations ->
                    adapter.submitList(reservations)
                }
            }
        }
    }
}