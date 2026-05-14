package com.jalsanchay.tracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [RainfallEntry::class, User::class], version = 2, exportSchema = false)
abstract class RainfallDatabase : RoomDatabase() {

    abstract fun rainfallDao(): RainfallDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: RainfallDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `users` (" +
                            "`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "`name` TEXT NOT NULL, " +
                            "`mobile` TEXT NOT NULL, " +
                            "`email` TEXT NOT NULL, " +
                            "`passwordHash` TEXT NOT NULL)"
                )
            }
        }

        fun getDatabase(context: Context): RainfallDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RainfallDatabase::class.java,
                    "rainfall_database"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
