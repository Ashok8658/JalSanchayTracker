package com.jalsanchay.tracker.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\'J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b0\u0007H\'J\u0010\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\'J \u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\'J\u0018\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00072\u0006\u0010\u0010\u001a\u00020\rH\'J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\'\u00a8\u0006\u0012"}, d2 = {"Lcom/jalsanchay/tracker/data/RainfallDao;", "", "delete", "", "entry", "Lcom/jalsanchay/tracker/data/RainfallEntry;", "getAllEntries", "Lkotlinx/coroutines/flow/Flow;", "", "getTotalWaterCollected", "", "getWaterCollectedInPeriod", "startEpochDays", "", "endEpochDays", "getWaterCollectedToday", "todayEpochDays", "insert", "app_debug"})
@androidx.room.Dao()
public abstract interface RainfallDao {
    
    @androidx.room.Insert(onConflict = 1)
    public abstract long insert(@org.jetbrains.annotations.NotNull()
    com.jalsanchay.tracker.data.RainfallEntry entry);
    
    @androidx.room.Delete()
    public abstract int delete(@org.jetbrains.annotations.NotNull()
    com.jalsanchay.tracker.data.RainfallEntry entry);
    
    @androidx.room.Query(value = "SELECT * FROM rainfall_entries ORDER BY dateEpochDays DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<com.jalsanchay.tracker.data.RainfallEntry>> getAllEntries();
    
    @androidx.room.Query(value = "SELECT SUM(waterCollectedLiters) FROM rainfall_entries")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getTotalWaterCollected();
    
    @androidx.room.Query(value = "SELECT SUM(waterCollectedLiters) FROM rainfall_entries WHERE dateEpochDays = :todayEpochDays")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getWaterCollectedToday(long todayEpochDays);
    
    @androidx.room.Query(value = "SELECT SUM(waterCollectedLiters) FROM rainfall_entries WHERE dateEpochDays >= :startEpochDays AND dateEpochDays <= :endEpochDays")
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Double> getWaterCollectedInPeriod(long startEpochDays, long endEpochDays);
}