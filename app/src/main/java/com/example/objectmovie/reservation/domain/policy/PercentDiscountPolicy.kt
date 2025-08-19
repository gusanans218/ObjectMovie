package com.example.objectmovie.reservation.domain.policy

import com.example.objectmovie.generic.Money

/**
 * "정률 할인 정책" 클래스
 * - 요금(fee)의 일정 비율(percent)을 할인해줌
 * - 예: 10% 할인
 */
class PercentDiscountPolicy(
    private val percent: Double // 할인 비율 (0.1 = 10%)
) : DiscountPolicy() {

    override fun getDiscountAmount(fee: Money): Money {
        // 요금에 비율을 곱해 할인 금액 산출
        return fee * percent
    }
}
