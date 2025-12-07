package com.example.gamestore.model

import java.io.Serializable

data class Game(
    val title: String,
    val company: String,
    val description: String,
    val backgroundResId: Int,
    val items: List<ShopItem>
) : Serializable

