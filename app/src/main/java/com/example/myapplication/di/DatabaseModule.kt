package com.example.myapplication.di

import android.content.Context
import androidx.room.Room
import com.example.myapplication.data.local.dao.*
import com.example.myapplication.data.local.database.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "renovation_assistant_db"
        ).build()
    }
    
    @Provides
    fun provideBudgetProjectDao(database: AppDatabase): BudgetProjectDao {
        return database.budgetProjectDao()
    }
    
    @Provides
    fun provideBudgetItemDao(database: AppDatabase): BudgetItemDao {
        return database.budgetItemDao()
    }
    
    @Provides
    fun provideCalculationHistoryDao(database: AppDatabase): LoanCalculationHistoryDao {
        return database.calculationHistoryDao()
    }
    
    @Provides
    fun provideMembershipDao(database: AppDatabase): MembershipDao {
        return database.membershipDao()
    }
    
    @Provides
    fun provideSettingsDao(database: AppDatabase): SettingsDao {
        return database.settingsDao()
    }
}
