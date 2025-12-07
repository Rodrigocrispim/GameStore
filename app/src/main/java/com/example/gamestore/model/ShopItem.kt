package com.example.gamestore.model

import java.io.Serializable

data class ShopItem(
    val name: String,
    val description: String,
    val price: Double,
    val imageResId: Int
) : Serializable

