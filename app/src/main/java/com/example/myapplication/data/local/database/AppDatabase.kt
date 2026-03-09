package com.example.myapplication.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.myapplication.data.local.dao.*
import com.example.myapplication.data.local.entity.*

@Database(
    entities = [
        BudgetProjectEntity::class,
        BudgetItemEntity::class,
        LoanCalculationHistoryEntity::class,
        MembershipEntity::class,
        SettingsEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun budgetProjectDao(): BudgetProjectDao
    abstract fun budgetItemDao(): BudgetItemDao
    abstract fun calculationHistoryDao(): LoanCalculationHistoryDao
    abstract fun membershipDao(): MembershipDao
    abstract fun settingsDao(): SettingsDao
}
