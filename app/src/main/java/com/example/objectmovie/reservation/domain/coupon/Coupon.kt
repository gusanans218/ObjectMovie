package com.example.objectmovie.reservation.domain.coupon

import com.example.objectmovie.generic.Money

data class Coupon(
    val title: String,
    val discountAmount: Money = Money.Companion.ZERO
) {
    override fun toString(): String {
        return "$title (${discountAmount})"
    }
}