package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
abstract class BprDatabase : RoomDatabase() {
    abstract fun bprDao(): BprDao

    companion object {
        @Volatile
        private var INSTANCE: BprDatabase? = null

        fun getInstance(context: Context): BprDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    BprDatabase::class.java,
                    "bpr_restaurant_db"
                ).fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
