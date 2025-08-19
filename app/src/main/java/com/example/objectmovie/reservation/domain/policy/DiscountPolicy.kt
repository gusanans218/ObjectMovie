package com.example.objectmovie.reservation.domain.policy

import com.example.objectmovie.generic.Money
/**
 * 할인 정책의 추상 클래스 (전략 패턴의 Strategy 역할)
 *
 * - 공통된 인터페이스(추상 메서드)만 정의하고
 * - 실제 구현(금액 할인, 비율 할인, 무할인 등)은 하위 클래스에서 결정
 *
 * -> 이렇게 하면 새로운 할인 정책을 추가할 때 기존 코드를 수정하지 않고
 *    새로운 클래스를 만들기만 하면 되므로, OCP(개방-폐쇄 원칙)를 지킬 수 있음.
 *
 *  예매 요금 계산 시 DiscountPolicy만 바라보고 동작하므로, 할인 정책을 바꿔도
 *  Screening, Reservation 같은 도메인 코드가 영향을 받지 않음
 *    →  낮은 결합도, 높은 응집도 설계
 */
abstract class DiscountPolicy {
    /** 주어진 요금(fee)에 대해 얼마를 할인할지 계산하는 추상 메서드 */
    abstract fun getDiscountAmount(fee: Money): Money
}