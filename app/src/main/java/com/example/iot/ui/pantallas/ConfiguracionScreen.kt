package com.example.iot.ui.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.iot.data.AppConfig

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfiguracionScreen(onBackClick: () -> Unit) {
    // Usamos estados locales para editar antes de guardar
    var limiteCO2 by remember { mutableStateOf(AppConfig.limiteCO2) }
    var limiteDistancia by remember { mutableStateOf(AppConfig.limiteDistancia) }
    
    var mensaje by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ajustes de Alertas") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp)
            ) {
                // Sección Calidad de Aire
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Límite de Alerta CO2", fontWeight = FontWeight.Bold)
                        Text(
                            "Se activará la alerta si supera este valor",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text(
                            text = "${limiteCO2.toInt()} PPM",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        
                        Slider(
                            value = limiteCO2,
                            onValueChange = { limiteCO2 = it },
                            valueRange = 200f..1000f,
                            steps = 15
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Sección Distancia
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Límite de Alerta Distancia", fontWeight = FontWeight.Bold)
                        Text(
                            "Se activará la alerta si es menor a este valor",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text(
                            text = "${limiteDistancia.toInt()} cm",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        
                        Slider(
                            value = limiteDistancia,
                            onValueChange = { limiteDistancia = it },
                            valueRange = 5f..100f,
                            steps = 19
                        )
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                if (mensaje.isNotEmpty()) {
                    Text(
                        text = mensaje,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Button(
                    onClick = {
                        // Guardar en la configuración global
                        AppConfig.limiteCO2 = limiteCO2
                        AppConfig.limiteDistancia = limiteDistancia
                        mensaje = "Configuración guardada correctamente"
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.Save, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Guardar Cambios")
                }
            }
        }
    }
}