package com.example.gamestore

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gamestore.model.Game
import com.example.gamestore.model.ShopItem
import com.example.gamestore.ui.theme.GameStoreTheme
import kotlinx.coroutines.launch
// IMPORTANTE: Importar os componentes da pasta view
import com.example.gamestore.view.GameHeader
import com.example.gamestore.view.ItemDetailSheet
import com.example.gamestore.view.ItemRow

class GameDetailActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Controller: Receber dados do Intent
        @Suppress("DEPRECATION")
        val game = intent.getSerializableExtra("GAME_KEY") as? Game

        if (game == null) {
            finish()
            return
        }

        setContent {
            GameStoreTheme {
                // Gestão de Estado (Controller Logic)
                val sheetState = rememberModalBottomSheetState()
                var showBottomSheet by remember { mutableStateOf(false) }
                var selectedItem by remember { mutableStateOf<ShopItem?>(null) }
                val scope = rememberCoroutineScope()

                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text(game.title) },
                            navigationIcon = {
                                IconButton(onClick = { finish() }) {
                                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                                }
                            },
                            actions = {
                                IconButton(onClick = {}) {
                                    Icon(Icons.Default.FavoriteBorder, contentDescription = "Like")
                                }
                            }
                        )
                    }
                ) { padding ->
                    // View: Layout da página
                    LazyColumn(
                        modifier = Modifier
                            .padding(padding)
                            .padding(16.dp)
                    ) {
                        item {
                            // View: Header
                            GameHeader(game = game)
                            Spacer(modifier = Modifier.height(24.dp))
                            Text(
                                "Purchasable Items",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                        }

                        items(game.items) { item ->
                            // View: Linha do item
                            ItemRow(item = item) {
                                selectedItem = item
                                showBottomSheet = true
                            }
                        }
                    }

                    // Lógica da Bottom Sheet
                    if (showBottomSheet && selectedItem != null) {
                        ModalBottomSheet(
                            onDismissRequest = { showBottomSheet = false },
                            sheetState = sheetState
                        ) {
                            // View: Conteúdo da Sheet
                            ItemDetailSheet(
                                item = selectedItem!!,
                                onBuyClick = {
                                    // Lógica de Compra (Controller)
                                    scope.launch { sheetState.hide() }.invokeOnCompletion {
                                        showBottomSheet = false
                                    }
                                    Toast.makeText(
                                        applicationContext,
                                        "Acabou de comprar o item ${selectedItem!!.name} por $${selectedItem!!.price}",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}