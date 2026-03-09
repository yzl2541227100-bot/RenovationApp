package com.example.myapplication.domain.repository

import com.example.myapplication.domain.model.BudgetCategory
import com.example.myapplication.domain.model.BudgetItem
import kotlinx.coroutines.flow.Flow

interface BudgetItemRepository {
    suspend fun addItem(item: BudgetItem): Long
    suspend fun getItemsByCategory(projectId: Long, category: BudgetCategory): List<BudgetItem>
    suspend fun updateItem(item: BudgetItem)
    suspend fun deleteItem(id: Long)
    fun observeItems(projectId: Long): Flow<List<BudgetItem>>
}
