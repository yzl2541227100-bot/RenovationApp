package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.BudgetItemDao
import com.example.myapplication.data.local.entity.BudgetItemEntity
import com.example.myapplication.domain.model.BudgetCategory
import com.example.myapplication.domain.model.BudgetItem
import com.example.myapplication.domain.repository.BudgetItemRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import javax.inject.Inject

class BudgetItemRepositoryImpl @Inject constructor(
    private val itemDao: BudgetItemDao
) : BudgetItemRepository {
    
    override suspend fun addItem(item: BudgetItem): Long {
        val entity = item.toEntity()
        return itemDao.insert(entity)
    }
    
    override suspend fun getItemsByCategory(projectId: Long, category: BudgetCategory): List<BudgetItem> {
        return itemDao.getByCategory(projectId, category.name).map { it.toDomain() }
    }
    
    override suspend fun updateItem(item: BudgetItem) {
        itemDao.update(item.toEntity())
    }
    
    override suspend fun deleteItem(id: Long) {
        val entity = BudgetItemEntity(
            id = id,
            projectId = 0,
            category = "",
            itemName = "",
            amount = 0.0,
            date = 0,
            note = null,
            parentItemId = null
        )
        itemDao.delete(entity)
    }
    
    override fun observeItems(projectId: Long): Flow<List<BudgetItem>> {
        return itemDao.observeByProject(projectId).map { entities ->
            entities.map { it.toDomain() }
        }
    }
    
    private fun BudgetItem.toEntity(): BudgetItemEntity {
        return BudgetItemEntity(
            id = id,
            projectId = projectId,
            category = category.name,
            itemName = itemName,
            amount = amount,
            date = date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli(),
            note = note,
            parentItemId = null
        )
    }
    
    private fun BudgetItemEntity.toDomain(): BudgetItem {
        return BudgetItem(
            id = id,
            projectId = projectId,
            category = BudgetCategory.valueOf(category),
            itemName = itemName,
            amount = amount,
            date = LocalDate.ofInstant(Instant.ofEpochMilli(date), ZoneId.systemDefault()),
            note = note,
            subItems = emptyList()
        )
    }
}
