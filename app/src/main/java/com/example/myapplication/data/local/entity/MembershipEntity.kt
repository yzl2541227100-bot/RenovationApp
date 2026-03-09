package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "membership")
data class MembershipEntity(
    @PrimaryKey
    val id: Long = 1,
    val isPremium: Boolean,
    val expiryDate: Long?,
    val purchasedAt: Long?
)
