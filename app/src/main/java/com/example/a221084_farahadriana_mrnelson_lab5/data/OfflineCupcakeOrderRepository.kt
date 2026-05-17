package com.example.a221084_farahadriana_mrnelson_lab5.data

import kotlinx.coroutines.flow.Flow

/**
 * Offline implementation of [CupcakeOrderRepository] backed by Room via [CupcakeOrderDao].
 */
class OfflineCupcakeOrderRepository(
    private val cupcakeOrderDao: CupcakeOrderDao
) : CupcakeOrderRepository {

    override fun getAllOrdersStream(): Flow<List<CupcakeOrder>> =
        cupcakeOrderDao.getAllOrders()

    override suspend fun insertOrder(order: CupcakeOrder) =
        cupcakeOrderDao.insert(order)

    override suspend fun updateOrder(order: CupcakeOrder) =
        cupcakeOrderDao.update(order)

    override suspend fun deleteOrder(order: CupcakeOrder) =
        cupcakeOrderDao.delete(order)
}