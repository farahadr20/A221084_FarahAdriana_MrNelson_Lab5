package com.example.a221084_farahadriana_mrnelson_lab5.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

/**
 * Room database that holds the [CupcakeOrder] table.
 * Follows the singleton pattern to prevent multiple instances from opening at the same time.
 */
@Database(entities = [CupcakeOrder::class], version = 1, exportSchema = false)
abstract class CupcakeDatabase : RoomDatabase() {

    abstract fun cupcakeOrderDao(): CupcakeOrderDao

    companion object {
        @Volatile
        private var Instance: CupcakeDatabase? = null

        fun getDatabase(context: Context): CupcakeDatabase {
            // Return existing instance or create a new one inside a synchronized block
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context,
                    CupcakeDatabase::class.java,
                    "cupcake_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}