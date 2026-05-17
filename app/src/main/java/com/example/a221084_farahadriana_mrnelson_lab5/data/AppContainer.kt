package com.example.a221084_farahadriana_mrnelson_lab5.data

import android.content.Context

/**
 * App container interface for dependency injection.
 */
interface AppContainer {
    val cupcakeOrderRepository: CupcakeOrderRepository
}

/**
 * [AppContainer] implementation that provides a Room-backed [CupcakeOrderRepository].
 */
class AppDataContainer(private val context: Context) : AppContainer {

    override val cupcakeOrderRepository: CupcakeOrderRepository by lazy {
        OfflineCupcakeOrderRepository(
            CupcakeDatabase.getDatabase(context).cupcakeOrderDao()
        )
    }
}