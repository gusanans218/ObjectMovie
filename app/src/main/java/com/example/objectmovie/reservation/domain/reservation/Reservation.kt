package com.example.objectmovie.reservation.domain.reservation

import com.example.objectmovie.generic.Money
import com.example.objectmovie.reservation.domain.customer.Customer
import com.example.objectmovie.reservation.domain.seat.SeatClass
import com.example.objectmovie.reservation.domain.snack.Snack
import com.example.objectmovie.reservation.domain.screening.Screening

data class Reservation(
    val customer: Customer,
    val screening: Screening,
    val fee: Money,
    val seatClass: SeatClass?,
    val snacks: List<Snack>?,
    val id: Long? = null
)