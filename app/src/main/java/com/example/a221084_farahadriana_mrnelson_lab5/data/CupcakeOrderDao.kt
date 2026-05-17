package com.example.a221084_farahadriana_mrnelson_lab5.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object) for the cupcake_orders table.
 * Provides methods to insert, update, delete, and query cupcake orders.
 */
@Dao
interface CupcakeOrderDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(order: CupcakeOrder)

    @Update
    suspend fun update(order: CupcakeOrder)

    @Delete
    suspend fun delete(order: CupcakeOrder)

    @Query("SELECT * FROM cupcake_orders ORDER BY id DESC")
    fun getAllOrders(): Flow<List<CupcakeOrder>>
}