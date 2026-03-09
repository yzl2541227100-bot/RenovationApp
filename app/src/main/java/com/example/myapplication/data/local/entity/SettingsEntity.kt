package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "settings")
data class SettingsEntity(
    @PrimaryKey
    val id: Long = 1,
    val isDarkMode: Boolean,
    val unit: String,
    val currency: String,
    val reminderEnabled: Boolean,
    val hasCompletedOnboarding: Boolean
)
