package com.example.myapplication.domain.model

import java.time.LocalDate

data class BudgetItem(
    val id: Long = 0,
    val projectId: Long,
    val category: BudgetCategory,
    val itemName: String,
    val amount: Double,
    val date: LocalDate = LocalDate.now(),
    val note: String? = null,
    val subItems: List<BudgetItem> = emptyList()
)
