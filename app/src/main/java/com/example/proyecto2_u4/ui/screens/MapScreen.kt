package com.example.proyecto2_u4.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.proyecto2_u4.data.tiendasCadiz
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapScreen(onBack: () -> Unit) {
    val cadiz = tiendasCadiz.firstOrNull()?.let { LatLng(it.latitud, it.longitud) }
        ?: LatLng(36.527, -6.2885)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mapa Tiendas") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { padding ->
        GoogleMap(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            cameraPositionState = rememberCameraPositionState {
                position = CameraPosition.fromLatLngZoom(cadiz, 14f)
            }
        ) {
            tiendasCadiz.forEach { tienda ->
                Marker(
                    state = MarkerState(position = LatLng(tienda.latitud, tienda.longitud)),
                    title = tienda.nombre,
                    snippet = tienda.productoPrincipal
                )
            }
        }
    }
}