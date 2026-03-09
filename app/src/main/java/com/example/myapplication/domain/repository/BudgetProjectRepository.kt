package com.example.myapplication.domain.repository

import com.example.myapplication.domain.model.BudgetProject
import kotlinx.coroutines.flow.Flow

interface BudgetProjectRepository {
    suspend fun createProject(project: BudgetProject): Long
    suspend fun getProject(id: Long): BudgetProject?
    suspend fun getAllProjects(): List<BudgetProject>
    suspend fun updateProject(project: BudgetProject)
    suspend fun deleteProject(id: Long)
    fun observeProjects(): Flow<List<BudgetProject>>
    suspend fun getProjectCount(): Int
}
