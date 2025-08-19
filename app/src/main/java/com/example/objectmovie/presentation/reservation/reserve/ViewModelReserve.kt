package com.example.objectmovie.presentation.reservation.reserve

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.objectmovie.generic.Money
import com.example.objectmovie.reservation.domain.coupon.Coupon
import com.example.objectmovie.reservation.domain.customer.Customer
import com.example.objectmovie.reservation.domain.customer.CustomerType
import com.example.objectmovie.reservation.domain.reservation.Reservation
import com.example.objectmovie.reservation.domain.seat.SeatClass
import com.example.objectmovie.reservation.domain.snack.Snack
import com.example.objectmovie.reservation.domain.usecase.UseCaseReservation
import com.example.objectmovie.reservation.domain.DummyData
import com.example.objectmovie.reservation.domain.reservation.ReservationOptions
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ViewModelReserve @Inject constructor(
    private val useCaseReservation: UseCaseReservation
) : ViewModel() {
    // 상영 더미 데이터
    private val screening = DummyData.screeningDummyData[0]
    // 쿠폰 더미 데이터
    val couponDataList: List<Coupon> = listOf(
        Coupon("선택 안함"),
        Coupon("할인 쿠폰", Money.wons(1_000L)),
        Coupon("할인 쿠폰", Money.wons(2_000L)),
        Coupon("할인 쿠폰", Money.wons(3_000L)),
        Coupon("할인 쿠폰", Money.wons(4_000L)),
    )

    // 현재 사용중인 데이터
    private val _flowStateData = MutableStateFlow(initStateData())
    // 현재 UI에 사용중인 데이터
    val flowStateUi : StateFlow<StateUiReserve> = _flowStateData
        .map(StateDataReserve::toUiState)
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(FLOW_STOP_TIMEOUT),
            initialValue = _flowStateData.value.toUiState()
        )

    // 예약 데이터
    private val _result = MutableStateFlow<Reservation?>(null)
    val result: StateFlow<Reservation?> = _result

    // 고객 타입 지정
    fun selectCustomerType(type: CustomerType) {
        _flowStateData.update { it.copy(customer = it.customer.copy(type = type)) }
    }

    // 좌석 타입 지정
    fun selectSeatClass(seatClass: SeatClass) {
        _flowStateData.update { it.copy(seatClass = seatClass) }
    }

    // 간식 추가 및 제거
    fun setSnack(snack: Snack, isChecked: Boolean) {
        val updatedSnacks = _flowStateData.value.snacks.toMutableList()
        if (isChecked) {
            if (!updatedSnacks.contains(snack)) updatedSnacks.add(snack)
        } else {
            updatedSnacks.remove(snack)
        }
        _flowStateData.update { it.copy(snacks = updatedSnacks) }
    }

    // 쿠폰 적용
    fun applyCoupon(coupon: Coupon) {
        _flowStateData.update { it.copy(coupon = coupon) }
    }

    // 예약 함수
    fun reserve() {
        val state = _flowStateData.value

        val options = ReservationOptions(
            seatClass = state.seatClass,
            snacks = state.snacks.toList(),
            coupon = state.coupon
        )

        viewModelScope.launch(Dispatchers.IO) {
            val result = useCaseReservation.reserve(state.customer, screening, options)
            _result.value = result
        }
    }

    // 초기 데이터
    private fun initStateData(): StateDataReserve {
        return StateDataReserve(
            customer = Customer(1L, "테스트", CustomerType.NORMAL),
            screening = screening,
            coupon = couponDataList[0],
            snacks = emptyList(),
            seatClass = SeatClass.AClass
        )
    }

    // 데이터 초기화
    fun clearResult() {
        _result.value = null
        _flowStateData.value = initStateData()
    }

    companion object {
        const val FLOW_STOP_TIMEOUT = 5_000L
    }
}