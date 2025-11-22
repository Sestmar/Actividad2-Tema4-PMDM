// ui/theme/Theme.kt
package com.example.proyecto2_u4.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CustomColorScheme = lightColorScheme(
    primary = MdPrimaryBlue,
    onPrimary = Color.White,
    secondary = MdAccentOrange,
    surfaceVariant = MdSurfaceVariant,
    background = MdCardBackground, // Fondo principal personalizado
    onBackground = Color(0xFF222134)
    // ... puedes personalizar más si deseas
)

@Composable
fun Proyecto2_U4Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CustomColorScheme,
        typography = Typography(),
        content = content
    )
}