package com.example.objectmovie.reservation.domain.customer

import com.example.objectmovie.generic.Money
import com.example.objectmovie.reservation.domain.policy.AmountDiscountPolicy
import com.example.objectmovie.reservation.domain.policy.DiscountPolicy
import com.example.objectmovie.reservation.domain.policy.NoneDiscountPolicy
import com.example.objectmovie.reservation.domain.policy.PercentDiscountPolicy

enum class CustomerType {
    NORMAL {
        override fun discountPolicy(): DiscountPolicy = NoneDiscountPolicy()
    },
    YOUTH {
        // 아이들은 20퍼센트 할인
        override fun discountPolicy(): DiscountPolicy = PercentDiscountPolicy(0.2)
    },
    SENIOR {
        // 시니어들은 2천원 할인
        override fun discountPolicy(): DiscountPolicy = AmountDiscountPolicy(Money.wons(2_000))
    };

    abstract fun discountPolicy(): DiscountPolicy
}