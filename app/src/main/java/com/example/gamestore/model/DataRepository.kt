package com.example.gamestore.model

import com.example.gamestore.R

object DataRepository {
    fun getGames(): List<Game> {
        return listOf(
            // JOGO 1: CS2
            Game(
                title = "Counter-Strike 2",
                company = "Valve",
                description = "O maior FPS competitivo do mundo, agora com gráficos atualizados e mecânicas de fumo dinâmicas.",
                backgroundResId = R.drawable.game_cs2,
                items = listOf(
                    ShopItem("Karambit Knife", "Faça curva com acabamento Fade raro.", 250.00, R.drawable.item_cs2_knife),
                    ShopItem("M4A4 Howl", "Skin lendária e proibida de nível Contrabando.", 120.50, R.drawable.item_cs2_m4),
                    ShopItem("AK-47 Vulcan", "Design desportivo de alta tecnologia.", 85.99, R.drawable.item_cs2_ak47)
                )
            ),
            // JOGO 2: iRacing
            Game(
                title = "iRacing",
                company = "iRacing.com",
                description = "O simulador de corridas mais realista do mercado, focado em competição online.",
                backgroundResId = R.drawable.game_iracing,
                items = listOf(
                    ShopItem("Ferrari 488 GT3", "Carro de competição italiano de alta performance.", 11.95, R.drawable.item_iracing_ferrari),
                    ShopItem("Acura ARX-06", "Protótipo LMDh para corridas de resistência.", 11.95, R.drawable.item_iracing_acura),
                    ShopItem("Ford Mustang", "Clássico americano adaptado para NASCAR.", 5.00, R.drawable.item_iracing_ford)
                )
            ),
            // JOGO 3: Rocket League
            Game(
                title = "Rocket League",
                company = "Psyonix",
                description = "Futebol com carros movidos a foguete. Caótico e divertido.",
                backgroundResId = R.drawable.game_rocket,
                items = listOf(
                    ShopItem("Fennec Car", "Chassis popular entre profissionais.", 5.00, R.drawable.item_rocket_car),
                    ShopItem("Zomba Wheels", "Rodas exóticas com animação colorida.", 15.00, R.drawable.item_rocket_wheel),
                    ShopItem("Thermal Boost", "Rastro de fumo colorido para o boost.", 2.99, R.drawable.item_rocket_smoke)
                )
            )
        )
    }
}

