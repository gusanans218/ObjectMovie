package com.example.objectmovie.reservation.domain.seat

import com.example.objectmovie.generic.Money

enum class SeatClass(
    val displayName: String,
    val fee: Money
) {
    AClass("A", Money.ZERO),
    BClass("B", Money.wons(1000)),
    CClass("C", Money.wons(2000)),
    DClass("D", Money.wons(3000));

    override fun toString(): String = displayName
}