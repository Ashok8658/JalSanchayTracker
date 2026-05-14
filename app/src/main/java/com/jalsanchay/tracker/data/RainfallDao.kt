package com.jalsanchay.tracker.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RainfallDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(entry: RainfallEntry): Long

    @Delete
    fun delete(entry: RainfallEntry): Int

    @Query("SELECT * FROM rainfall_entries ORDER BY dateEpochDays DESC")
    fun getAllEntries(): Flow<List<RainfallEntry>>

    @Query("SELECT SUM(waterCollectedLiters) FROM rainfall_entries")
    fun getTotalWaterCollected(): Flow<Double?>

    @Query("SELECT SUM(waterCollectedLiters) FROM rainfall_entries WHERE dateEpochDays = :todayEpochDays")
    fun getWaterCollectedToday(todayEpochDays: Long): Flow<Double?>
    
    @Query("SELECT SUM(waterCollectedLiters) FROM rainfall_entries WHERE dateEpochDays >= :startEpochDays AND dateEpochDays <= :endEpochDays")
    fun getWaterCollectedInPeriod(startEpochDays: Long, endEpochDays: Long): Flow<Double?>
}
