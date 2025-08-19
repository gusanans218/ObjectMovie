package com.example.objectmovie.reservation.domain.repository

import com.example.objectmovie.reservation.domain.reservation.Reservation

interface ReservationRepository {
    /**
     * 예약 정보를 저장하고, 저장된 예약의 ID를 반환
     */
    fun save(reservation: Reservation): Long

    /**
     * 모든 예약 목록을 조회
     **/
    fun findAll(): List<Reservation>

    /**
     * 특정 ID에 해당하는 예약을 조회
     **/
    fun findById(id: Long): Reservation?
}