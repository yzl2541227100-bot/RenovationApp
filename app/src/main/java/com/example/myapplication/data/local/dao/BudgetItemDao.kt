package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.BudgetItemEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BudgetItemDao {
    @Insert
    suspend fun insert(item: BudgetItemEntity): Long
    
    @Query("SELECT * FROM budget_items WHERE projectId = :projectId ORDER BY date DESC")
    fun observeByProject(projectId: Long): Flow<List<BudgetItemEntity>>
    
    @Query("SELECT * FROM budget_items WHERE projectId = :projectId AND category = :category ORDER BY date DESC")
    suspend fun getByCategory(projectId: Long, category: String): List<BudgetItemEntity>
    
    @Update
    suspend fun update(item: BudgetItemEntity)
    
    @Delete
    suspend fun delete(item: BudgetItemEntity)
}
