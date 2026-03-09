package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.MembershipEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface MembershipDao {
    @Query("SELECT * FROM membership WHERE id = 1")
    fun observe(): Flow<MembershipEntity?>
    
    @Query("SELECT * FROM membership WHERE id = 1")
    suspend fun get(): MembershipEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(membership: MembershipEntity)
    
    @Update
    suspend fun update(membership: MembershipEntity)
}
