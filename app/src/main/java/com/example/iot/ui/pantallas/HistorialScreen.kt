package com.example.iot.ui.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.*

// Modelo simple para el historial
data class RegistroHistorial(
    val tipo: String,
    val valor: Float,
    val fecha: Long
)

// Datos simulados
val datosHistorial = listOf(
    RegistroHistorial("aire", 450f, System.currentTimeMillis() - 1000 * 60 * 5),
    RegistroHistorial("distancia", 15.5f, System.currentTimeMillis() - 1000 * 60 * 15),
    RegistroHistorial("aire", 720f, System.currentTimeMillis() - 1000 * 60 * 30), // Alerta
    RegistroHistorial("aire", 300f, System.currentTimeMillis() - 1000 * 60 * 60),
    RegistroHistorial("distancia", 80.2f, System.currentTimeMillis() - 1000 * 60 * 120),
    RegistroHistorial("distancia", 5.0f, System.currentTimeMillis() - 1000 * 60 * 180), // Alerta
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistorialScreen(onBackClick: () -> Unit) {
    val dateFormat = SimpleDateFormat("dd/MM HH:mm", Locale.getDefault())

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Historial de Mediciones") },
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
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(datosHistorial) { registro ->
                    HistorialItem(registro, dateFormat)
                }
            }
        }
    }
}

@Composable
fun HistorialItem(registro: RegistroHistorial, dateFormat: SimpleDateFormat) {
    val esAlerta = (registro.tipo == "aire" && registro.valor > 600) || 
                   (registro.tipo == "distancia" && registro.valor < 20)
    
    val icono = if (registro.tipo == "aire") Icons.Default.Air else Icons.Default.Straighten
    val unidad = if (registro.tipo == "aire") "PPM" else "cm"
    val colorIcono = if (esAlerta) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary

    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (esAlerta) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = if (esAlerta) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (registro.tipo == "aire") "Calidad de Aire" else "Sensor de Distancia",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyLarge
                )
                Text(
                    text = dateFormat.format(Date(registro.fecha)),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            
            Text(
                text = "%.1f %s".format(registro.valor, unidad),
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium,
                color = if (esAlerta) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}