package com.example.iot

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.random.Random

@Composable
fun Sensores(onBackClick: () -> Unit = {}) {

    // VARIABLES PARA GUARDAR DATOS
    var calidadAire by remember { mutableStateOf(300) }
    var distancia by remember { mutableStateOf(45.7f) }
    var encendido by remember { mutableStateOf(true) }

    //  SIMULAR DATOS CADA 3 SEGUNDOS
    LaunchedEffect(encendido) {
        while (encendido) {
            delay(3000) // Esperar 3 segundos

            // Cambiar los valores automáticamente
            calidadAire = Random.nextInt(200, 800)
            distancia = Random.nextFloat() * 90f + 10f
        }
    }

    // INTERFAZ PRINCIPAL
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Text(
            "Multi-Herramienta IoT",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))


        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Sensor MQ-2",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Calidad del Aire: $calidadAire",
                    style = MaterialTheme.typography.headlineSmall
                )
                // Mostrar alerta si es peligroso
                if (calidadAire > 600) {
                    Text(
                        "ALERTA: Aire peligroso",
                        color = Color.Red
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // SENSOR 2: DISTANCIA
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Sensor HC-SR04",
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Distancia: ${"%.1f".format(distancia)} cm",
                    style = MaterialTheme.typography.headlineSmall
                )

                if (distancia < 20) {
                    Text(
                        "ALERTA: Objeto cercano",
                        color = Color.Red
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))


        Button(
            onClick = { encendido = !encendido },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (encendido) "Apagar Sensores" else "Encender Sensores")
        }

        Spacer(modifier = Modifier.height(16.dp))


        Button(
            onClick = onBackClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver al Login")
        }
    }
}

@Composable
fun SensoresPreview() {
    Sensores()
}