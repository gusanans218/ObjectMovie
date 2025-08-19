package com.example.objectmovie.reservation.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.objectmovie.reservation.room.converter.CustomerTypeConverter
import com.example.objectmovie.reservation.room.converter.SeatClassConverter
import com.example.objectmovie.reservation.room.converter.SnackConverter
import com.example.objectmovie.reservation.room.persistence.ReservationRoomDAO
import com.example.objectmovie.reservation.room.entity.ReservationEntity

@Database(
    entities = [
        ReservationEntity::class,
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(SeatClassConverter::class, CustomerTypeConverter::class, SnackConverter::class) // 등록
abstract class ReservationDatabase : RoomDatabase() {
    abstract fun reservationDao(): ReservationRoomDAO
}