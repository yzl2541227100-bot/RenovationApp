package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "loan_calculation_history")
data class LoanCalculationHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val totalPrice: Double,
    val downPaymentRatio: Double,
    val loanYears: Int,
    val interestRate: Double,
    val loanType: String,
    val repaymentMethod: String,
    val monthlyPayment: Double,
    val totalInterest: Double,
    val calculatedAt: Long
)
