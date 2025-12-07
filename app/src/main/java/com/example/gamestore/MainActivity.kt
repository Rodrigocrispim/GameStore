package com.example.gamestore

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gamestore.model.DataRepository
import com.example.gamestore.ui.theme.GameStoreTheme
import com.example.gamestore.view.GameCard
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.size
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Controller: Obtém os dados do Model
        val gamesList = DataRepository.getGames()

        setContent {
            GameStoreTheme {
                Scaffold(
                    // Bottom Bar visual
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                icon = { Icon(Icons.Default.Star, contentDescription = null) },
                                label = { Text("Featured") },
                                selected = true,
                                onClick = {}
                            )
                            NavigationBarItem(
                                icon = {
                                    Icon(

                                        painter = painterResource(id = R.drawable.history),
                                        contentDescription = null,
                                        modifier = Modifier.size(24.dp)
                                    )
                                },
                                label = { Text("History") },
                                selected = false,
                                onClick = {}
                            )
                            NavigationBarItem(
                                icon = { Icon(Icons.Default.Person, contentDescription = null) },
                                label = { Text("Profile") },
                                selected = false,
                                onClick = {}
                            )
                        }
                    }
                ) { padding ->
                    // Layout Principal
                    Column(
                        modifier = Modifier
                            .padding(padding)
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Game Store",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )

                        // Lista de Jogos
                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            items(gamesList) { game ->
                                // View: Usa o componente que está na pasta view
                                GameCard(game = game) {
                                    // Navegação via Intent
                                    val intent = Intent(this@MainActivity, GameDetailActivity::class.java)
                                    intent.putExtra("GAME_KEY", game)
                                    startActivity(intent)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}