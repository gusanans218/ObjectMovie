package com.example.objectmovie.reservation.domain.snack

import com.example.objectmovie.generic.Money

enum class Snack(
    val label: String,
    val fee: Money
) {
    COKE("콜라", Money.wons(2_000)),
    NACHO("나초", Money.wons(5_000)),
    POPCORN("팝콘", Money.wons(10_000));
    // 새로운 음식을 추가하고싶으면 여기 아래에 추가
    // CHICKEN("치킨", Money.wons(15_000)),
}