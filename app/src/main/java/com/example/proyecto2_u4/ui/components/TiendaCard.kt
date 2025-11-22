package com.example.proyecto2_u4.ui.components

import android.content.Context
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.unit.IntOffset
import com.example.proyecto2_u4.R
import com.example.proyecto2_u4.data.Tienda
import com.example.proyecto2_u4.utils.SoundPlayer
import kotlinx.coroutines.launch

@OptIn(ExperimentalAnimationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun TiendaCard(
    tienda: Tienda,
    context: Context,
    onClick: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var verDetalle by rememberSaveable { mutableStateOf(false) }

    val transition = updateTransition(targetState = verDetalle, label = "detalle")
    val escala by transition.animateFloat(label = "scale") { if (it) 1.09f else 1f }
    val elev by transition.animateDp(label = "elevation") { if (it) 20.dp else 8.dp }
    val shadowColor by transition.animateColor(label = "shadowColor") { if (it) Color(0xFFB388FF) else Color(0x22000000) }

    val translationX = remember { Animatable(0f) }
    var showOferta by rememberSaveable { mutableStateOf(tienda.oferta) }

    // PARPADEO: amarillo solo si hay oferta activa
    val colorAmarillo = Color(0xFFFFEB3B)
    val colorBlanco = MaterialTheme.colorScheme.surfaceVariant
    val flashAnim = remember { Animatable(0f) }
    LaunchedEffect(showOferta) {
        if (showOferta) {
            while (true) {
                flashAnim.animateTo(1f, tween(350))
                flashAnim.animateTo(0f, tween(350))
            }
        } else {
            flashAnim.snapTo(0f)
        }
    }
    val bgColor = lerp(colorBlanco, colorAmarillo, flashAnim.value)

    // --- Diálogo para ver imagen completa ---
    var showFullScreenImage by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 12.dp)
            .scale(escala)
            .offset { IntOffset(translationX.value.toInt(), 0) }
            .pointerInput(Unit) {
                detectHorizontalDragGestures(
                    onDragEnd = {
                        scope.launch {
                            when {
                                translationX.value > 150f -> {
                                    if (!showOferta) showOferta = true
                                    SoundPlayer.play(context, R.raw.cash_register)
                                    translationX.animateTo(0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
                                }
                                translationX.value < -150f -> {
                                    if (showOferta) showOferta = false
                                    SoundPlayer.play(context, R.raw.explosion)
                                    translationX.animateTo(0f, spring(dampingRatio = Spring.DampingRatioMediumBouncy))
                                }
                                else -> {
                                    translationX.animateTo(0f, spring(dampingRatio = Spring.DampingRatioHighBouncy))
                                }
                            }
                        }
                    },
                    onHorizontalDrag = { _, dragAmount ->
                        scope.launch {
                            translationX.snapTo(translationX.value + dragAmount)
                        }
                    }
                )
            },
        shape = RoundedCornerShape(30.dp),
        border = BorderStroke(
            2.dp,
            if (showOferta) Color(0xFFFFA000) else Color(0xFFB39DDB)
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = elev),
        colors = CardDefaults.cardColors(containerColor = bgColor)
    ) {
        Row(
            modifier = Modifier
                .padding(start = 8.dp, end = 18.dp, top = 18.dp, bottom = 18.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Imagen circular y grande, pulsa para ver full-screen dialog
            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(Color.White, shape = CircleShape)
                    .shadow(15.dp, CircleShape)
                    .clip(CircleShape)
                    .clickable { showFullScreenImage = true },
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(tienda.foto),
                    contentDescription = tienda.nombre,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                )
            }
            Spacer(modifier = Modifier.width(18.dp))
            // Datos a la derecha
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(9.dp)
            ) {
                Text(
                    tienda.nombre,
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp,
                    color = MaterialTheme.colorScheme.primary,
                    style = if (verDetalle)
                        TextStyle(shadow = Shadow(color = shadowColor, blurRadius = 12f))
                    else TextStyle()
                )
                Text(
                    tienda.calle, fontSize = 15.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    "Producto principal: ${tienda.productoPrincipal}",
                    fontSize = 13.sp, color = Color(0xFF5D6067)
                )
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = { verDetalle = !verDetalle },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (verDetalle) Color(0xFFFF9800) else Color(0xFF1976D2),
                            contentColor = Color.White
                        ),
                        elevation = ButtonDefaults.buttonElevation(4.dp),
                        contentPadding = PaddingValues(
                            horizontal = 32.dp, vertical = 6.dp
                        )
                    ) {
                        Text(
                            if (verDetalle) "Ocultar detalle" else "Ver detalle",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                AnimatedVisibility(
                    visible = verDetalle,
                    enter = fadeIn(tween(450)) + expandVertically(),
                    exit = fadeOut(tween(350)) + shrinkVertically()
                ) {
                    Text(
                        tienda.descripcion,
                        modifier = Modifier.padding(top = 12.dp, bottom = 6.dp),
                        fontSize = 14.5.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                AnimatedVisibility(
                    visible = showOferta,
                    enter = fadeIn(tween(700)) + expandVertically(),
                    exit = fadeOut(tween(700)) + shrinkVertically()
                ) {
                    Text(
                        "¡Oferta activa!",
                        color = Color(0xFFE65100),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        modifier = Modifier
                            .background(Color(0xFFFFF59D), shape = RoundedCornerShape(15.dp))
                            .padding(horizontal = 11.dp, vertical = 3.dp)
                    )
                }
            }
        }
    }

    // Diálogo de imagen completa (Lightbox)
    if (showFullScreenImage) {
        Dialog(
            onDismissRequest = { showFullScreenImage = false },
            properties = DialogProperties(
                usePlatformDefaultWidth = false
            )
        ) {
            Box(
                Modifier
                    .fillMaxSize()
                    .background(Color(0xCC000000)) // Fondo oscurecido
                    .clickable { showFullScreenImage = false }, // Salir al pulsar fuera
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(tienda.foto),
                    contentDescription = "Imagen tienda full screen",
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .aspectRatio(1f)
                        .clip(RoundedCornerShape(27.dp))
                        .background(Color.White)
                )
            }
        }
    }
}