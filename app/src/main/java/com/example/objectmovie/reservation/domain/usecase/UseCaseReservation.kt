package com.example.objectmovie.reservation.domain.usecase

import com.example.objectmovie.reservation.domain.reservation.Reservation
import com.example.objectmovie.reservation.domain.reservation.ReservationOptions
import com.example.objectmovie.reservation.domain.customer.Customer
import com.example.objectmovie.reservation.domain.screening.Screening

/**
 *
 * - 애플리케이션 계층에서 예약과 관련된 핵심 기능을 정의하는 계약(Contract)
 * - UI (Activity/Fragment/ViewModel)는 이 인터페이스를 의존하여 기능을 호출
 * - 실제 동작은 ImplmentUseCaseReservation 같은 구현체가 담당
 *
 * SRP (단일 책임 원칙):
 *   → 예약 생성 및 조회라는 예약 관련 핵심 로직만 정의
 *
 * DIP (의존성 역전 원칙):
 *   → UI는 인터페이스(UseCaseReservation)에만 의존 → 구체 구현체(ImplmentUseCaseReservation)는 DI로 주입됨
 */
interface UseCaseReservation {

    /**
     * 새로운 예약 생성
     *
     * 예:
     * - 고객 A가 영화 B를 프리미엄 좌석 + 팝콘 옵션으로 예약
     * - 도메인 로직(Screening.reserve)을 통해 요금 계산 → Repository.save로 저장
     */
    fun reserve(customer: Customer, screening: Screening, options: ReservationOptions?): Reservation

    /**
     * 전체 예약 목록 조회
     * - 예약 내역 화면에서 RecyclerView로 전체 예약 내역 표시
     */
    fun getReservations(): List<Reservation>

    /**
     * 특정 예약 단건 조회
     */
    fun getReservation(id: Long): Reservation?
}
