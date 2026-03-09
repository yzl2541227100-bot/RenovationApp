package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.LoanCalculationHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface LoanCalculationHistoryDao {
    @Insert
    suspend fun insert(history: LoanCalculationHistoryEntity): Long
    
    @Query("SELECT * FROM loan_calculation_history ORDER BY calculatedAt DESC")
    fun observeAll(): Flow<List<LoanCalculationHistoryEntity>>
    
    @Delete
    suspend fun delete(history: LoanCalculationHistoryEntity)
    
    @Query("DELETE FROM loan_calculation_history")
    suspend fun deleteAll()
}
