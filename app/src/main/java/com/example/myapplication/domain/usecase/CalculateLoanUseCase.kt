package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.model.*
import javax.inject.Inject
import kotlin.math.pow

class CalculateLoanUseCase @Inject constructor() {
    
    suspend fun execute(params: LoanParams): LoanResult {
        val loanAmount = params.totalPrice * (1 - params.downPaymentRatio)
        val monthlyRate = params.interestRate / 12 / 100
        val totalMonths = params.loanYears * 12
        
        return when (params.repaymentMethod) {
            RepaymentMethod.EQUAL_PRINCIPAL_AND_INTEREST -> {
                calculateEqualPrincipalAndInterest(loanAmount, monthlyRate, totalMonths)
            }
            RepaymentMethod.EQUAL_PRINCIPAL -> {
                calculateEqualPrincipal(loanAmount, monthlyRate, totalMonths)
            }
        }
    }
    
    private fun calculateEqualPrincipalAndInterest(
        loanAmount: Double,
        monthlyRate: Double,
        totalMonths: Int
    ): LoanResult {
        val monthlyPayment = loanAmount * monthlyRate * (1 + monthlyRate).pow(totalMonths) /
                ((1 + monthlyRate).pow(totalMonths) - 1)
        
        val schedule = mutableListOf<RepaymentScheduleItem>()
        var remainingPrincipal = loanAmount
        
        for (month in 1..totalMonths) {
            val interest = remainingPrincipal * monthlyRate
            val principal = monthlyPayment - interest
            remainingPrincipal -= principal
            
            schedule.add(
                RepaymentScheduleItem(
                    month = month,
                    monthlyPayment = monthlyPayment,
                    principal = principal,
                    interest = interest,
                    remainingPrincipal = remainingPrincipal.coerceAtLeast(0.0)
                )
            )
        }
        
        val totalPayment = monthlyPayment * totalMonths
        val totalInterest = totalPayment - loanAmount
        
        return LoanResult(
            monthlyPayment = monthlyPayment,
            totalInterest = totalInterest,
            totalPayment = totalPayment,
            schedule = schedule
        )
    }
    
    private fun calculateEqualPrincipal(
        loanAmount: Double,
        monthlyRate: Double,
        totalMonths: Int
    ): LoanResult {
        val principalPerMonth = loanAmount / totalMonths
        val schedule = mutableListOf<RepaymentScheduleItem>()
        var remainingPrincipal = loanAmount
        var totalPayment = 0.0
        
        for (month in 1..totalMonths) {
            val interest = remainingPrincipal * monthlyRate
            val monthlyPayment = principalPerMonth + interest
            remainingPrincipal -= principalPerMonth
            totalPayment += monthlyPayment
            
            schedule.add(
                RepaymentScheduleItem(
                    month = month,
                    monthlyPayment = monthlyPayment,
                    principal = principalPerMonth,
                    interest = interest,
                    remainingPrincipal = remainingPrincipal.coerceAtLeast(0.0)
                )
            )
        }
        
        val totalInterest = totalPayment - loanAmount
        val firstMonthPayment = schedule.firstOrNull()?.monthlyPayment ?: 0.0
        
        return LoanResult(
            monthlyPayment = firstMonthPayment,
            totalInterest = totalInterest,
            totalPayment = totalPayment,
            schedule = schedule
        )
    }
}
