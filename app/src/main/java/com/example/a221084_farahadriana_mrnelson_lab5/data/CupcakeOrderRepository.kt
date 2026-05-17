package com.example.a221084_farahadriana_mrnelson_lab5.data

import kotlinx.coroutines.flow.Flow

/**
 * Repository interface that provides insert, update, delete, and retrieve
 * of [CupcakeOrder] from the data source.
 */
interface CupcakeOrderRepository {

    /**
     * Retrieve all cupcake orders from the data source as a stream.
     */
    fun getAllOrdersStream(): Flow<List<CupcakeOrder>>

    /**
     * Insert a cupcake order into the data source.
     */
    suspend fun insertOrder(order: CupcakeOrder)

    /**
     * Update an existing cupcake order in the data source.
     */
    suspend fun updateOrder(order: CupcakeOrder)

    /**
     * Delete a cupcake order from the data source.
     */
    suspend fun deleteOrder(order: CupcakeOrder)
}