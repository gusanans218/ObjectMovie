package com.example.objectmovie.presentation.reservation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.objectmovie.reservation.domain.reservation.Reservation
import com.example.objectmovie.reservation.domain.usecase.UseCaseReservation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ViewModelReservationList @Inject constructor(
    private val useCaseReservation: UseCaseReservation
) : ViewModel() {

    private val _reservations = MutableStateFlow<List<Reservation>>(emptyList())
    val reservations: StateFlow<List<Reservation>> = _reservations

    init {
        fetchReservations()
    }

    private fun fetchReservations() {
        viewModelScope.launch(Dispatchers.IO) {
            _reservations.value = useCaseReservation.getReservations()
        }
    }
}