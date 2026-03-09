package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.BudgetItemDao
import com.example.myapplication.data.local.dao.BudgetProjectDao
import com.example.myapplication.data.local.entity.BudgetProjectEntity
import com.example.myapplication.domain.model.BudgetCategory
import com.example.myapplication.domain.model.BudgetItem
import com.example.myapplication.domain.model.BudgetProject
import com.example.myapplication.domain.repository.BudgetProjectRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import javax.inject.Inject

class BudgetProjectRepositoryImpl @Inject constructor(
    private val projectDao: BudgetProjectDao,
    private val itemDao: BudgetItemDao
) : BudgetProjectRepository {
    
    override suspend fun createProject(project: BudgetProject): Long {
        val entity = BudgetProjectEntity(
            name = project.name,
            houseArea = project.houseArea,
            totalBudget = project.totalBudget,
            createdAt = System.currentTimeMillis(),
            updatedAt = System.currentTimeMillis()
        )
        return projectDao.insert(entity)
    }
    
    override suspend fun getProject(id: Long): BudgetProject? {
        val entity = projectDao.getById(id) ?: return null
        val items = itemDao.observeByProject(id)
        return entity.toDomain(emptyList())
    }
    
    override suspend fun getAllProjects(): List<BudgetProject> {
        return projectDao.getAll().map { it.toDomain(emptyList()) }
    }
    
    override suspend fun updateProject(project: BudgetProject) {
        val entity = BudgetProjectEntity(
            id = project.id,
            name = project.name,
            houseArea = project.houseArea,
            totalBudget = project.totalBudget,
            createdAt = project.createdAt.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(),
            updatedAt = System.currentTimeMillis()
        )
        projectDao.update(entity)
    }
    
    override suspend fun deleteProject(id: Long) {
        val entity = projectDao.getById(id) ?: return
        projectDao.delete(entity)
    }
    
    override fun observeProjects(): Flow<List<BudgetProject>> {
        return projectDao.observeAll().map { entities ->
            entities.map { it.toDomain(emptyList()) }
        }
    }
    
    override suspend fun getProjectCount(): Int {
        return projectDao.getCount()
    }
    
    private fun BudgetProjectEntity.toDomain(items: List<BudgetItem>): BudgetProject {
        return BudgetProject(
            id = id,
            name = name,
            houseArea = houseArea,
            totalBudget = totalBudget,
            items = items,
            createdAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(createdAt), ZoneId.systemDefault()),
            updatedAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(updatedAt), ZoneId.systemDefault())
        )
    }
}
