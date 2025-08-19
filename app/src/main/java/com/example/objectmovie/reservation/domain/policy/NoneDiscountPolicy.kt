package com.example.objectmovie.reservation.domain.policy

import com.example.objectmovie.generic.Money
import com.example.objectmovie.reservation.domain.policy.DiscountPolicy

/**
 * "무할인 정책" 클래스
 * - 할인이 아예 없는 경우를 표현
 * - 할인 금액은 항상 0원
 *
 * -> Null 대신 "의미 있는 객체"를 제공하는 Null Object 패턴의 예시이기도 함.
 */
class NoneDiscountPolicy : DiscountPolicy() {
    override fun getDiscountAmount(fee: Money): Money {
        return Money.ZERO
    }
}
