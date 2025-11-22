package com.example.proyecto2_u4.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.proyecto2_u4.data.tiendasCadiz
import com.example.proyecto2_u4.ui.components.TiendaCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    onShowMap: () -> Unit,
    onShowSensors: () -> Unit
) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tiendas Cádiz") },
                actions = {
                    IconButton(onClick = onShowMap) {
                        Icon(Icons.Default.Map, contentDescription = "Mapa")
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Sensors, contentDescription = "Sensores") },
                    label = { Text("Sensores") },
                    selected = false,
                    onClick = onShowSensors
                )
            }
        }
    ) { padding ->
        LazyColumn(
            contentPadding = padding,
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(tiendasCadiz) { tienda ->
                TiendaCard(tienda = tienda, context = context) { /* OnClick ya gestiona sonido y animación */ }
            }
        }
    }
}