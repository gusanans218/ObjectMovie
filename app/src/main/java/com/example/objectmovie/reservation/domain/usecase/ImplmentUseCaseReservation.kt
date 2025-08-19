package com.example.objectmovie.reservation.domain.usecase

import com.example.objectmovie.reservation.domain.customer.Customer
import com.example.objectmovie.reservation.domain.repository.ReservationRepository
import com.example.objectmovie.reservation.domain.reservation.Reservation
import com.example.objectmovie.reservation.domain.reservation.ReservationOptions
import com.example.objectmovie.reservation.domain.screening.Screening
import javax.inject.Inject

/**
 *
 * - 예약 조회에서 예약을 불러올 때 사용
 * - Domain Layer의 Repository(ReservationRepository)에 의존하여 실제 데이터 저장/조회 수행
 * - "애플리케이션 서비스" 성격 → UI(Activity/Fragment)나 ViewModel은 이 UseCase만 호출하면 됨
 */
class ImplmentUseCaseReservation @Inject constructor(
    private val repository: ReservationRepository
) : UseCaseReservation {

    /**
     * 새로운 예약을 생성하는 기능
     *
     * 1. Screening(상영) 객체에 위임하여 Reservation 도메인 객체 생성
     * 2. 생성된 Reservation을 Repository에 저장 → 새로운 예약 ID 획득
     * 3. 저장된 ID를 포함한 Reservation 객체를 반환 (copy를 통해 id 갱신)
     */
    override fun reserve(customer: Customer, screening: Screening, options: ReservationOptions?): Reservation {
        val reservation = screening.reserve(customer, options)
        val newId = repository.save(reservation)
        return reservation.copy(id = newId)
    }

    /**
     * 전체 예약 목록 조회 (예약 조회에서 사용)
     *
     * - Repository에 저장된 모든 예약을 가져옴
     * - UI(ViewModel/Activity)는 이 결과를 리스트 형태로 보여줄 수 있음
     */
    override fun getReservations(): List<Reservation> {
        return repository.findAll()
    }

    /**
     * 특정 예약 단건 조회 (예약하고 바로 나서 뜨는 영수증 화면)
     *
     * - 예약 ID를 기반으로 Repository에서 검색
     * - 예약이 존재하지 않을 경우 null 반환
     */
    override fun getReservation(id: Long): Reservation? {
        return repository.findById(id)
    }
}
