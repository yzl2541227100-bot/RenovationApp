package com.example.myapplication.presentation.calculator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.model.*
import com.example.myapplication.domain.usecase.CalculateLoanUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CalculatorState(
    val totalPrice: String = "",
    val downPaymentRatio: String = "30",
    val loanYears: String = "30",
    val interestRate: String = "4.1",
    val loanType: LoanType = LoanType.COMMERCIAL,
    val repaymentMethod: RepaymentMethod = RepaymentMethod.EQUAL_PRINCIPAL_AND_INTEREST,
    val result: LoanResult? = null
)

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val calculateLoanUseCase: CalculateLoanUseCase
) : ViewModel() {
    
    private val _state = MutableStateFlow(CalculatorState())
    val state: StateFlow<CalculatorState> = _state.asStateFlow()
    
    fun updateTotalPrice(value: String) {
        _state.value = _state.value.copy(totalPrice = value)
    }
    
    fun updateDownPaymentRatio(value: String) {
        _state.value = _state.value.copy(downPaymentRatio = value)
    }
    
    fun updateLoanYears(value: String) {
        _state.value = _state.value.copy(loanYears = value)
    }
    
    fun updateInterestRate(value: String) {
        _state.value = _state.value.copy(interestRate = value)
    }
    
    fun calculate() {
        viewModelScope.launch {
            try {
                val params = LoanParams(
                    totalPrice = _state.value.totalPrice.toDoubleOrNull() ?: 0.0,
                    downPaymentRatio = (_state.value.downPaymentRatio.toDoubleOrNull() ?: 30.0) / 100,
                    loanYears = _state.value.loanYears.toIntOrNull() ?: 30,
                    interestRate = _state.value.interestRate.toDoubleOrNull() ?: 4.1,
                    loanType = _state.value.loanType,
                    repaymentMethod = _state.value.repaymentMethod
                )
                
                val result = calculateLoanUseCase.execute(params)
                _state.value = _state.value.copy(result = result)
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}
