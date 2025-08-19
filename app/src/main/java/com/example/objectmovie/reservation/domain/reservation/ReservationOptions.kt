package com.example.objectmovie.reservation.domain.reservation

import com.example.objectmovie.reservation.domain.seat.SeatClass
import com.example.objectmovie.reservation.domain.snack.Snack
import com.example.objectmovie.reservation.domain.coupon.Coupon
import com.example.objectmovie.reservation.domain.customer.Customer
import com.example.objectmovie.generic.Money
import com.example.objectmovie.reservation.domain.screening.Screening

data class ReservationOptions(
    val seatClass: SeatClass? = null,                  // 좌석 등급 (null이면 기본 AClass)
    val snacks: List<Snack> = emptyList(),             // 선택한 간식 리스트
    val coupon: Coupon? = null                         // 적용된 쿠폰 (선택 사항)
) {
    // 좌석 등급 요금 (기본 0원)
    fun seatClassFee(): Money = seatClass?.fee ?: Money.ZERO

    // 간식 총 요금 (기본 0원)
    fun totalSnackFee(): Money = snacks.fold(Money.ZERO) { acc, snack -> acc + snack.fee }

    // 쿠폰 할인 금액 (기본 0원)
    fun couponDiscount(): Money = coupon?.discountAmount ?: Money.ZERO

    // 총 결제 금액 계산 (음수일 경우 0원)
    fun totalFee(customer: Customer, screening: Screening): Money {
        val ticket = customer.calculateFee(screening.movie)
        val subtotal = ticket + seatClassFee() + totalSnackFee()
        val result = subtotal - couponDiscount()
        return if (result.isNegative()) Money.ZERO else result
    }

    companion object {
        fun empty(): ReservationOptions = ReservationOptions()
    }
}