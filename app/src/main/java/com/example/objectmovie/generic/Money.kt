package com.example.objectmovie.generic

import java.math.BigDecimal

/**
 * 금액을 표현하는 불변 클래스
 */
class Money private constructor(
    val amount: BigDecimal
) : Comparable<Money> {

    // 덧셈 연산자 오버로딩
    operator fun plus(other: Money): Money {
        return Money(this.amount + other.amount)
    }

    // 뺄셈 연산자 오버로딩
    operator fun minus(other: Money): Money {
        return Money(this.amount - other.amount)
    }

    // 곱셈 (비율 곱하기)
    operator fun times(percent: Double): Money {
        return Money(this.amount * BigDecimal.valueOf(percent))
    }

    // 나눗셈 (비율 나누기)
    operator fun div(divisor: Double): Money {
        return Money(this.amount.divide(BigDecimal.valueOf(divisor)))
    }

    // 비교 연산 지원 (Comparable)
    override operator fun compareTo(other: Money): Int {
        return this.amount.compareTo(other.amount)
    }

    // 특정 금액보다 작은지 확인
    fun isLessThan(other: Money): Boolean = this < other

    // 특정 금액보다 크거나 같은지 확인
    fun isGreaterThanOrEqual(other: Money): Boolean = this >= other

    // Long 타입으로 변환
    fun toLong(): Long = amount.toLong()

    // Double 타입으로 변환
    fun toDouble(): Double = amount.toDouble()

    // 음수인지 확인
    fun isNegative(): Boolean = amount < BigDecimal.ZERO

    // 문자열로 출력 (예: "12000 원")
    override fun toString(): String {
        val normalized = amount.stripTrailingZeros()
        val plain = normalized.toPlainString()
        return "$plain 원"
    }

    // 값 기반 동등성 비교
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Money) return false
        return this.toDouble() == other.toDouble()
    }

    override fun hashCode(): Int {
        return this.toDouble().hashCode()
    }

    companion object {
        val ZERO: Money = wons(0) // 0원

        // 원 단위 정수 금액 생성
        fun wons(amount: Long): Money = Money(BigDecimal.valueOf(amount))

        // 원 단위 실수 금액 생성
        fun wons(amount: Double): Money = Money(BigDecimal.valueOf(amount))

        // 컬렉션의 요소에 금액 변환 함수를 적용해 합산
        fun <T> sum(bags: Collection<T>, monetary: (T) -> Money): Money {
            return bags.fold(ZERO) { acc, item -> acc + monetary(item) }
        }
    }
}