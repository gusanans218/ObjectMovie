package com.example.objectmovie.reservation.domain.movie

import com.example.objectmovie.generic.Money
import com.example.objectmovie.reservation.domain.screening.Screening
import java.time.LocalDateTime

data class Movie(
    val title: String,
    val fee: Money,
)