package com.example.proyecto2_u4.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.proyecto2_u4.ui.screens.MainScreen
import com.example.proyecto2_u4.ui.screens.MapScreen
import com.example.proyecto2_u4.ui.screens.SensorsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "main") {
        composable("main") {
            MainScreen(
                onShowMap = { navController.navigate("map") },
                onShowSensors = { navController.navigate("sensors") }
            )
        }
        composable("map") {
            MapScreen(onBack = { navController.popBackStack() })
        }
        composable("sensors") {
            SensorsScreen(onBack = { navController.popBackStack() })
        }
    }
}