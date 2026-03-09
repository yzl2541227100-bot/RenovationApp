package com.example.myapplication.di

import com.example.myapplication.data.repository.BudgetItemRepositoryImpl
import com.example.myapplication.data.repository.BudgetProjectRepositoryImpl
import com.example.myapplication.domain.repository.BudgetItemRepository
import com.example.myapplication.domain.repository.BudgetProjectRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    
    @Binds
    @Singleton
    abstract fun bindBudgetProjectRepository(
        impl: BudgetProjectRepositoryImpl
    ): BudgetProjectRepository
    
    @Binds
    @Singleton
    abstract fun bindBudgetItemRepository(
        impl: BudgetItemRepositoryImpl
    ): BudgetItemRepository
}
