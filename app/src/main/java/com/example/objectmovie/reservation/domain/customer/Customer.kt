package com.example.objectmovie.reservation.domain.customer

import com.example.objectmovie.generic.Money
import com.example.objectmovie.reservation.domain.movie.Movie

data class Customer(
    val id: Long,
    val name: String,
    val type: CustomerType
) {
    // 고객 타입에 따른 할인 정책 적용된 비용 계산
    fun calculateFee(movie: Movie): Money {
        return movie.fee - type.discountPolicy().getDiscountAmount(movie.fee)
    }
}