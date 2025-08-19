package com.example.objectmovie.presentation.reservation.reserve

import com.example.objectmovie.generic.Money
import com.example.objectmovie.reservation.domain.coupon.Coupon
import com.example.objectmovie.reservation.domain.customer.Customer
import com.example.objectmovie.reservation.domain.seat.SeatClass
import com.example.objectmovie.reservation.domain.snack.Snack
import com.example.objectmovie.reservation.domain.screening.Screening
import java.text.NumberFormat
import java.util.Locale

data class StateDataReserve(
    val customer: Customer,
    val screening: Screening,
    val coupon: Coupon,
    val snacks: List<Snack>,
    val seatClass: SeatClass,
) {
    fun toUiState(): StateUiReserve {
        val seatFee = seatClass.fee
        val ticketFee = customer.calculateFee(screening.movie) + seatFee
        val snackFee = snacks.fold(Money.ZERO) { acc, snack -> acc + snack.fee }
        val movieDiscount = customer.type.discountPolicy().getDiscountAmount(screening.movie.fee)
        val discount = coupon.discountAmount
        val total = (ticketFee + snackFee - discount).coerceAtLeast(Money.ZERO)

        val format = NumberFormat.getCurrencyInstance(Locale.KOREA)

        return StateUiReserve(
            ticketFeeLabel = format.format(screening.movie.fee.plus(seatFee).amount),
            snackFeeLabel = format.format(snackFee.amount),
            discountLabel = "-${format.format(discount.plus(movieDiscount).amount)}",
            totalLabel = "${format.format(total.amount)}",
            snackLabels = snacks.map { it.label }
        )
    }
}