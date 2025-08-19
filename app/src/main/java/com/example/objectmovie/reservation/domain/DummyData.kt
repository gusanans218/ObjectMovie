package com.example.objectmovie.reservation.domain

import com.example.objectmovie.reservation.domain.movie.Movie
import com.example.objectmovie.reservation.domain.screening.Screening
import com.example.objectmovie.generic.Money
import java.time.LocalDateTime

object DummyData {
    // 영화 더미 데이터
    val movieDummyData = listOf(
        Movie("영화 제목", Money.wons(14_000))
    )

    // 상영 더미 데이터
    val screeningDummyData = listOf(
        Screening(movieDummyData[0], 0),
        Screening(movieDummyData[0], 1),
    )
}