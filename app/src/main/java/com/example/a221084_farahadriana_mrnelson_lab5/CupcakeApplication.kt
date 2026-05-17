package com.example.a221084_farahadriana_mrnelson_lab5

import android.app.Application
import com.example.a221084_farahadriana_mrnelson_lab5.data.AppContainer
import com.example.a221084_farahadriana_mrnelson_lab5.data.AppDataContainer

/**
 * Custom Application class. Initialises [AppDataContainer] so the Room database
 * and repository are available app-wide via [container].
 */
class CupcakeApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}