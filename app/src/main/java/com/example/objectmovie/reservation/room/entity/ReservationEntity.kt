package com.example.objectmovie.reservation.room.entity

import androidx.room.*
import com.example.objectmovie.reservation.domain.customer.CustomerType
import com.example.objectmovie.reservation.domain.seat.SeatClass
import com.example.objectmovie.reservation.domain.snack.Snack
import com.example.objectmovie.reservation.room.converter.CustomerTypeConverter
import com.example.objectmovie.reservation.room.converter.SeatClassConverter
import com.example.objectmovie.reservation.room.converter.SnackConverter

@Entity(
    tableName = "RESERVATION",
)
@TypeConverters(SnackConverter::class, SeatClassConverter::class, CustomerTypeConverter::class)
data class ReservationEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "ID")
    val id: Long? = null,

    @ColumnInfo(name = "CUSTOMER_ID")
    val customerId: Long,

    @ColumnInfo(name = "CUSTOMER_NAME")
    val customerName: String,

    @ColumnInfo(name = "CUSTOMER_TYPE")
    val customerType: CustomerType,

    @ColumnInfo(name = "SCREENING_ID")
    val screeningId: Long,

    // Money(BigDecimal) → long
    @ColumnInfo(name = "FEE")
    val fee: Long,

    @ColumnInfo(name = "SEAT_CLASS")
    val seatClass: SeatClass,

    @ColumnInfo(name = "SNACKS")
    val snacks: List<Snack>,
)