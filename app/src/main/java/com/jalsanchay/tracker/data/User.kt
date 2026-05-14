package com.jalsanchay.tracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val mobile: String,
    val email: String,
    val passwordHash: String // We will store a simple hash or plaintext for prototype
)
