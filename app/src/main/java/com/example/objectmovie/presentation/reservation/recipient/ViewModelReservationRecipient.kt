package com.example.objectmovie.presentation.reservation.recipient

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
class ViewModelReservationRecipient @Inject constructor(
    private val useCaseReservation: UseCaseReservation,
) : ViewModel() {
    private val _reservation = MutableStateFlow<Reservation?>(null)
    val reservation: StateFlow<Reservation?> = _reservation

    fun getReservationItem(id: Long){
        viewModelScope.launch(Dispatchers.IO) {
            _reservation.value = useCaseReservation.getReservation(id)
        }
    }
}