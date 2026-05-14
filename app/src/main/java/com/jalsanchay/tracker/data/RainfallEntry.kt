package com.jalsanchay.tracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "rainfall_entries")
data class RainfallEntry(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val dateEpochDays: Long, // Days since epoch for easy querying
    val rainfallMm: Double,
    val waterCollectedLiters: Double
)
