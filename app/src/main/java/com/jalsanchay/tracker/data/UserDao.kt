package com.jalsanchay.tracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface UserDao {
    @Insert
    fun insertUser(user: User): Long

    @Query("SELECT * FROM users WHERE mobile = :mobile AND passwordHash = :passwordHash LIMIT 1")
    fun getUserByMobileAndPassword(mobile: String, passwordHash: String): User?

    @Query("SELECT * FROM users WHERE id = :userId LIMIT 1")
    fun getUserById(userId: Int): User?
    
    @Query("SELECT * FROM users WHERE mobile = :mobile LIMIT 1")
    fun getUserByMobile(mobile: String): User?
}
