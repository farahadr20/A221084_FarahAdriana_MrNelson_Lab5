package com.example.a221084_farahadriana_mrnelson_lab5.data

import androidx.room.Entity
import androidx.room.PrimaryKey

//Entity data class represents a single cupcake order row in the Room database.

@Entity(tableName = "cupcake_orders")
data class CupcakeOrder(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val quantity: Int,
    val flavor: String,
    val date: String,
    val price: String
)