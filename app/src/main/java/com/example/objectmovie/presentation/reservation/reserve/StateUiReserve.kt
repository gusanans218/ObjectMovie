package com.example.objectmovie.presentation.reservation.reserve

data class StateUiReserve(
    val ticketFeeLabel: String,
    val snackFeeLabel: String,
    val discountLabel: String,
    val totalLabel: String,
    val snackLabels: List<String> = emptyList()
)