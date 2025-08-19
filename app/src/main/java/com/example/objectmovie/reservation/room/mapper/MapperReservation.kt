package com.example.objectmovie.reservation.room.mapper

import com.example.objectmovie.generic.Money
import com.example.objectmovie.reservation.domain.customer.Customer
import com.example.objectmovie.reservation.domain.reservation.Reservation
import com.example.objectmovie.reservation.domain.seat.SeatClass
import com.example.objectmovie.reservation.room.entity.ReservationEntity
import com.example.objectmovie.reservation.domain.DummyData

object MapperReservation {
    fun toEntity(reservation: Reservation): ReservationEntity {
        return ReservationEntity(
            id = reservation.id,
            customerId = reservation.customer.id,
            customerName = reservation.customer.name,
            customerType = reservation.customer.type,
            screeningId = reservation.screening.id!!,
            fee = reservation.fee.amount.longValueExact(),
            seatClass = reservation.seatClass ?: SeatClass.AClass,
            snacks = reservation.snacks ?: emptyList()
        )
    }

    fun toDomain(e: ReservationEntity): Reservation {
        return Reservation(
            customer = Customer(
                id = e.customerId,
                name = e.customerName,
                type = e.customerType // Enum
            ),
            screening = DummyData.screeningDummyData.first { it.id == e.screeningId },
            fee = Money.wons(e.fee),
            seatClass = e.seatClass,
            snacks = e.snacks,
            id = e.id
        )
    }
}