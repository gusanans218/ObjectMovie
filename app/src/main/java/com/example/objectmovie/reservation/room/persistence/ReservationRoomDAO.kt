package com.example.objectmovie.reservation.room.persistence

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.objectmovie.reservation.room.entity.ReservationEntity

@Dao
interface ReservationRoomDAO {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    fun save(reservation: ReservationEntity): Long

    //  전체 예약 내역 불러오기
    @Query("SELECT * FROM RESERVATION")
    fun findAll(): List<ReservationEntity>

    // id에 맞는 내역 불러오기
    @Query("SELECT * FROM RESERVATION WHERE id = :id")
    fun findById(id: Long): ReservationEntity?
}