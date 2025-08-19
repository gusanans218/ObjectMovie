package com.example.objectmovie.reservation.domain.screening

import com.example.objectmovie.generic.Money
import com.example.objectmovie.reservation.domain.customer.Customer
import com.example.objectmovie.reservation.domain.movie.Movie
import com.example.objectmovie.reservation.domain.reservation.Reservation
import com.example.objectmovie.reservation.domain.reservation.ReservationOptions
import java.time.LocalDateTime
import java.time.ZoneId

data class Screening(
    val movie: Movie,
    val id: Long? = null
) {


    /**
     * - 고객(Customer)와 선택 옵션(ReservationOptions)을 받아 Reservation(예약)을 생성하는 메서드
     * - ReservationOptions는 좌석 등급, 스낵, 할인 정책 등을 포함할 수 있음
     * */
    fun reserve(customer: Customer, options: ReservationOptions?): Reservation {
        val safeOptions = options ?: ReservationOptions.Companion.empty()
        // 전체 금액 계산 (옵션이 없으면 기본값 ZERO)
        val total = options?.totalFee(customer, this) ?: Money.Companion.ZERO
        return Reservation(customer, this, total, safeOptions.seatClass, safeOptions.snacks)
    }
}