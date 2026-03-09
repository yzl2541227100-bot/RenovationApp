package com.example.myapplication.domain.model

data class LoanParams(
    val totalPrice: Double,           // 房屋总价
    val downPaymentRatio: Double,     // 首付比例
    val loanYears: Int,               // 贷款年限
    val interestRate: Double,         // 贷款利率
    val loanType: LoanType,           // 贷款类型
    val repaymentMethod: RepaymentMethod // 还款方式
)
