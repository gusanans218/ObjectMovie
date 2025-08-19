package com.example.objectmovie.reservation.domain.policy

import com.example.objectmovie.generic.Money

/**
 * "정액 할인 정책" 클래스
 * - 특정 금액(discountAmount)을 고정적으로 할인해줌
 * - 예: 1,000원 할인 쿠폰
 */
class AmountDiscountPolicy(
    private val discountAmount: Money // 고정 할인 금액
) : DiscountPolicy() {

    override fun getDiscountAmount(fee: Money): Money {
        // 무조건 같은 금액을 할인
        return discountAmount
    }
}
