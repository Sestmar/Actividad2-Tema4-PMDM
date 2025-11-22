package com.example.proyecto2_u4.ui.screens

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BrightnessHigh
import androidx.compose.material.icons.filled.DeviceHub
import androidx.compose.material.icons.filled.ScreenRotation
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SensorsScreen(onBack: () -> Unit) {
    // Uso el contexto local para obtener el SensorManager
    val context = LocalContext.current
    val sensorManager = remember { context.getSystemService(Context.SENSOR_SERVICE) as SensorManager }

    // Estos states almacenan los valores en tiempo real de cada sensor
    var acc by remember { mutableStateOf(listOf(0f,0f,0f)) }
    var gyro by remember { mutableStateOf(listOf(0f,0f,0f)) }
    var light by remember { mutableStateOf(0f) }

    // Registro los listeners solo cuando la pantalla está activa
    DisposableEffect(sensorManager) {
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                event ?: return
                when (event.sensor.type) {
                    Sensor.TYPE_ACCELEROMETER -> acc = event.values.toList()
                    Sensor.TYPE_GYROSCOPE -> gyro = event.values.toList()
                    Sensor.TYPE_LIGHT -> light = event.values[0]
                }
            }
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }
        // Registro listeners solo si el sensor existe (¡es más seguro!)
        sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)?.let {
            sensorManager.registerListener(listener, it, SensorManager.SENSOR_DELAY_UI)
        }
        sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)?.let {
            sensorManager.registerListener(listener, it, SensorManager.SENSOR_DELAY_UI)
        }
        sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)?.let {
            sensorManager.registerListener(listener, it, SensorManager.SENSOR_DELAY_UI)
        }
        // Cuando salgo de la pantalla, libero los listeners para no consumir recursos
        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    // Título visual con icono animado y color del tema
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Sensors, contentDescription = null, tint = Color(0xFF1976D2))
                        Spacer(Modifier.width(8.dp))
                        Text("Sensores del dispositivo", color = Color(0xFF1976D2))
                    }
                },
                navigationIcon = {
                    // Botón de volver; uso un icono diferente por estética tech
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.DeviceHub, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFE3EAFD))
            )
        },
        // Fondo general de pantalla pálido, acorde con el theme de la app
        containerColor = Color(0xFFF2F8FF)
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(22.dp) // más aire en los márgenes
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Card para el acelerómetro con icono y color Material You
            SensorCard(
                title = "Acelerómetro",
                icon = Icons.Default.ScreenRotation,
                color = Color(0xFF1976D2), // azul Material
                values = listOf(
                    "X" to acc[0].format(),
                    "Y" to acc[1].format(),
                    "Z" to acc[2].format()
                ),
                unit = "m/s²"
            )
            // Card para el giroscopio
            SensorCard(
                title = "Giroscopio",
                icon = Icons.Default.DeviceHub,
                color = Color(0xFF009688), // teal Material
                values = listOf(
                    "X" to gyro[0].format(),
                    "Y" to gyro[1].format(),
                    "Z" to gyro[2].format()
                ),
                unit = "rad/s"
            )
            // Card para el sensor de luz ambiental
            SensorCard(
                title = "Luz ambiental",
                icon = Icons.Default.BrightnessHigh,
                color = Color(0xFFFFA000), // naranja Material
                values = listOf("Lux" to light.format()),
                unit = "lux"
            )
        }
    }
}

@Composable
private fun SensorCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color,
    values: List<Pair<String, String>>,
    unit: String
) {
    // Card visual separada para cada sensor, con color, icono y esquema Material3
    Card(
        shape = RoundedCornerShape(25.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 96.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icono dentro de círculo de fondo suave
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .background(color.copy(alpha=0.12f), shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(35.dp))
            }
            Spacer(Modifier.width(18.dp))
            // La información del sensor se muestra aquí, con etiquetas y valores grandes
            Column {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 17.sp, color = color)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                    for ((label, value) in values) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(label, fontWeight = FontWeight.Medium, color = Color.Gray, fontSize = 13.sp)
                            Text(
                                value,
                                color = Color(0xFF222134),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 2.dp)
                            )
                        }
                    }
                    // Unidad bien visible al final
                    Text(unit, color = Color.Gray, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(top=8.dp, start=8.dp))
                }
            }
        }
    }
}

// Esta extensión me deja mostrar los floats con dos decimales
private fun Float.format(numDigits: Int = 2): String = "%.${numDigits}f".format(this)