package com.example.myapplication.domain.model

data class LoanResult(
    val monthlyPayment: Double,       // 月供
    val totalInterest: Double,        // 总利息
    val totalPayment: Double,         // 还款总额
    val schedule: List<RepaymentScheduleItem> = emptyList() // 还款明细
)

data class RepaymentScheduleItem(
    val month: Int,
    val monthlyPayment: Double,
    val principal: Double,
    val interest: Double,
    val remainingPrincipal: Double
)
