package com.example.objectmovie.reservation.room.converter

import androidx.room.TypeConverter
import com.example.objectmovie.reservation.domain.seat.SeatClass

object SeatClassConverter {

    // SeatClass.A → "A"
    @TypeConverter
    @JvmStatic
    fun fromSeatClass(seatClass: SeatClass?): String? = seatClass?.name

    // "A" → SeatClass.A
    @TypeConverter
    @JvmStatic
    fun toSeatClass(name: String?): SeatClass? =
        name?.let { SeatClass.valueOf(it) }
}