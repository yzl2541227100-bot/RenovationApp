package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budget_projects")
data class BudgetProjectEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val houseArea: Double,
    val totalBudget: Double,
    val createdAt: Long,
    val updatedAt: Long
)
