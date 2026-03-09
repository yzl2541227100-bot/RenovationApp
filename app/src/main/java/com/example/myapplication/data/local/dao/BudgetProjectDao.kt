package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.BudgetProjectEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BudgetProjectDao {
    @Insert
    suspend fun insert(project: BudgetProjectEntity): Long
    
    @Query("SELECT * FROM budget_projects WHERE id = :id")
    suspend fun getById(id: Long): BudgetProjectEntity?
    
    @Query("SELECT * FROM budget_projects ORDER BY updatedAt DESC")
    fun observeAll(): Flow<List<BudgetProjectEntity>>
    
    @Query("SELECT * FROM budget_projects ORDER BY updatedAt DESC")
    suspend fun getAll(): List<BudgetProjectEntity>
    
    @Update
    suspend fun update(project: BudgetProjectEntity)
    
    @Delete
    suspend fun delete(project: BudgetProjectEntity)
    
    @Query("SELECT COUNT(*) FROM budget_projects")
    suspend fun getCount(): Int
}
