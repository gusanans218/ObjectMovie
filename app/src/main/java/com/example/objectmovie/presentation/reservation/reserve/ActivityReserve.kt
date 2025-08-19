package com.example.objectmovie.presentation.reservation.reserve

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.objectmovie.presentation.reservation.recipient.ActivityReservationRecipient
import com.example.objectmovie.reservation.domain.customer.CustomerType
import com.example.objectmovie.reservation.domain.seat.SeatClass
import com.example.objectmovie.reservation.domain.snack.Snack
import com.example.objectmovie.R
import com.example.objectmovie.databinding.ActivityReservationBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

@AndroidEntryPoint
class ActivityReserve : AppCompatActivity() {

    private lateinit var binding: ActivityReservationBinding
    private val viewModel: ViewModelReserve by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReservationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCustomerRadioGroup()    // 고객 타입 선택
        setupSeatRadioGroup()        // 좌석 등급 선택
        setupSnackCheckboxes()       // 간식 선택
        setupCouponSpinner()         // 쿠폰 선택
        setupReserveButton()         // 예약 버튼
        collectUiState()             // UI 상태 반영
        collectResult()              // 예약 완료 처리
    }

    // 고객 타입 라디오 버튼 설정
    private fun setupCustomerRadioGroup() {
        binding.normalCustomerRadioButton.isChecked = true
        binding.customerTypeRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            val type = when (checkedId) {
                R.id.normalCustomerRadioButton -> CustomerType.NORMAL
                R.id.youthCustomerRadioButton -> CustomerType.YOUTH
                R.id.seniorCustomerRadioButton -> CustomerType.SENIOR
                else -> CustomerType.NORMAL
            }
            viewModel.selectCustomerType(type)
        }
    }

    // 좌석 등급 라디오 버튼 설정
    private fun setupSeatRadioGroup() {
        binding.aSeatRadioButton.isChecked = true
        binding.classRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            val seat = when (checkedId) {
                R.id.aSeatRadioButton -> SeatClass.AClass
                R.id.bSeatRadioButton -> SeatClass.BClass
                R.id.cSeatRadioButton -> SeatClass.CClass
                R.id.dSeatRadioButton -> SeatClass.DClass
                else -> SeatClass.AClass
            }
            viewModel.selectSeatClass(seat)
        }
    }

    // 간식 체크박스 설정
    private fun setupSnackCheckboxes() {
        binding.cokeCheckBox.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setSnack(Snack.COKE, isChecked)
        }
        binding.popcornCheckBox.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setSnack(Snack.POPCORN, isChecked)
        }
        binding.nachoCheckBox.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setSnack(Snack.NACHO, isChecked)
        }
    }

    // 선택 UI 초기화
    private fun resetView(){
        binding.normalCustomerRadioButton.isChecked = true
        binding.aSeatRadioButton.isChecked = true
        binding.cokeCheckBox.isChecked = false
        binding.popcornCheckBox.isChecked = false
        binding.nachoCheckBox.isChecked = false
        binding.couponSpinner.setSelection(0)

    }

    // 쿠폰 스피너 설정
    private fun setupCouponSpinner() {
        val coupons = viewModel.couponDataList
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, coupons)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.couponSpinner.adapter = adapter
        binding.couponSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                viewModel.applyCoupon(coupons[position])
            }
            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    // 예약 버튼 클릭 시 처리
    private fun setupReserveButton() {
        binding.reservationButton.setOnClickListener {
            viewModel.reserve()
        }
    }

    // 예약 완료 시 영수증 화면으로 이동
    private fun collectResult(){
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.result.collect { result ->
                    if(result != null){
                        startActivity(Intent(this@ActivityReserve, ActivityReservationRecipient::class.java).apply {
                            putExtra("reservationId", result.id)
                        })
                        // 2초 후 상태 초기화 (UI 리셋)
                        Handler(Looper.myLooper()!!).postDelayed({
                            viewModel.clearResult()
                            resetView()
                        }, 2000)
                    }
                }
            }
        }
    }

    // UI 상태 수집 및 금액 등 표시 갱신
    private fun collectUiState() {
        val zeroString = "-${NumberFormat.getCurrencyInstance(Locale.KOREA).format(0)}"
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.RESUMED) {
                viewModel.flowStateUi.collect { ui ->
                    binding.moviePriceTextView.text = "${ui.ticketFeeLabel}원"
                    binding.snackPriceTextView.text = "${ui.snackFeeLabel}원"
                    binding.discountPriceTextView.text = "${ui.discountLabel}원"
                    binding.totalPriceTextView.text = "${ui.totalLabel}원"
                    binding.discountPriceLayout.isVisible = ui.discountLabel != zeroString
                }
            }
        }
    }
}