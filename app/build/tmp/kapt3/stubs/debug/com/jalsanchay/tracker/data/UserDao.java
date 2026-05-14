package com.jalsanchay.tracker.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\'J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\bH\'J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\'J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0003H\'\u00a8\u0006\u000e"}, d2 = {"Lcom/jalsanchay/tracker/data/UserDao;", "", "getUserById", "Lcom/jalsanchay/tracker/data/User;", "userId", "", "getUserByMobile", "mobile", "", "getUserByMobileAndPassword", "passwordHash", "insertUser", "", "user", "app_debug"})
@androidx.room.Dao()
public abstract interface UserDao {
    
    @androidx.room.Insert()
    public abstract long insertUser(@org.jetbrains.annotations.NotNull()
    com.jalsanchay.tracker.data.User user);
    
    @androidx.room.Query(value = "SELECT * FROM users WHERE mobile = :mobile AND passwordHash = :passwordHash LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract com.jalsanchay.tracker.data.User getUserByMobileAndPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String mobile, @org.jetbrains.annotations.NotNull()
    java.lang.String passwordHash);
    
    @androidx.room.Query(value = "SELECT * FROM users WHERE id = :userId LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract com.jalsanchay.tracker.data.User getUserById(int userId);
    
    @androidx.room.Query(value = "SELECT * FROM users WHERE mobile = :mobile LIMIT 1")
    @org.jetbrains.annotations.Nullable()
    public abstract com.jalsanchay.tracker.data.User getUserByMobile(@org.jetbrains.annotations.NotNull()
    java.lang.String mobile);
}