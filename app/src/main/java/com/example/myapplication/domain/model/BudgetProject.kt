package com.example.myapplication.domain.model

import java.time.LocalDateTime

data class BudgetProject(
    val id: Long = 0,
    val name: String,
    val houseArea: Double,
    val totalBudget: Double,
    val items: List<BudgetItem> = emptyList(),
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
) {
    val totalSpent: Double
        get() = items.sumOf { it.amount }
    
    val remainingBudget: Double
        get() = totalBudget - totalSpent
    
    val spentPercentage: Double
        get() = if (totalBudget > 0) (totalSpent / totalBudget) * 100 else 0.0
}
