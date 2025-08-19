package com.example.objectmovie.reservation.room.repository

import com.example.objectmovie.reservation.domain.reservation.Reservation
import com.example.objectmovie.reservation.domain.repository.ReservationRepository
import com.example.objectmovie.reservation.room.mapper.MapperReservation
import com.example.objectmovie.reservation.room.persistence.ReservationRoomDAO
import javax.inject.Inject

// DB 접근을 직접 하지 않고 ReservationRoomDAO에 위임
// Domain 객체(Reservation) ↔ Room Entity 변환은 MapperReservation이 담당

class ImplementReservationRepository @Inject constructor(
    private val reservationDao: ReservationRoomDAO
) : ReservationRepository {

    /**
     * 예약 저장
     * 1. Domain 모델(Reservation)을 Room Entity로 변환
     * 2. DAO를 통해 DB에 저장
     * 3. 저장된 예약의 ID(Long) 반환
     */

    override fun save(reservation: Reservation): Long {
        val entity = MapperReservation.toEntity(reservation)
        return reservationDao.save(entity)
    }

    /**
     * 모든 예약 조회
     * 1. DAO를 통해 DB에서 ReservationEntity 목록 조회
     * 2. 각 Entity를 Domain 모델(Reservation)로 변환
     * 3. Domain 모델 리스트 반환
     */

    override fun findAll(): List<Reservation> {
        return reservationDao.findAll().map { MapperReservation.toDomain(it) }
    }

    /**
     * ID로 특정 예약 조회
     * 1. DAO를 통해 ID에 해당하는 Entity 조회
     * 2. null이 아닌 경우 Domain 모델로 변환
     * 3. 존재하지 않으면 null 반환
     */

    override fun findById(id: Long): Reservation? {
        return reservationDao.findById(id)?.let { MapperReservation.toDomain(it) }
    }
}