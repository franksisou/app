package com.example.iot

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.iot.data.AppConfig
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener
import com.google.firebase.database.ktx.database
import com.google.firebase.ktx.Firebase
import kotlinx.coroutines.delay
import kotlin.random.Random

// Paleta R&M
val PortalGreenS = Color(0xFF97CE4C)
val PortalFluidS = Color(0xFF00B5CC)
val SpaceBlackS = Color(0xFF24282F)
val DarkSurfaceS = Color(0xFF3C3E44)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Sensores(
    tipoSensor: String, // "aire" o "distancia"
    onBackClick: () -> Unit = {}
) {
    // VARIABLES PARA GUARDAR DATOS
    var valorSensor by remember { mutableStateOf(0f) }
    var encendido by remember { mutableStateOf(true) }
    
    // Referencia a la base de datos
    val database = Firebase.database
    val myRef = database.getReference("sensores") // "sensores" es el nodo principal en Firebase

    // Configuración según el tipo de sensor
    val titulo = if (tipoSensor == "aire") "Calidad de Aire" else "Sensor de Distancia"
    val icono = if (tipoSensor == "aire") Icons.Default.Air else Icons.Default.Straighten
    val unidad = if (tipoSensor == "aire") " PPM" else " cm"
    val colorTema = if (tipoSensor == "aire") PortalGreenS else PortalFluidS
    
    // LEER DATOS DE FIREBASE REALTIME DATABASE
    DisposableEffect(tipoSensor) {
        val listener = object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                if (encendido) {
                    val valor = if (tipoSensor == "aire") {
                        // Lee el hijo "aire" del nodo "sensores". Ej: sensores -> aire : 400
                        // Se usa toFloat() de manera segura manejando nulos o tipos numéricos
                        snapshot.child("aire").getValue(Double::class.java)?.toFloat() ?: 0f
                    } else {
                        // Lee el hijo "distancia" del nodo "sensores". Ej: sensores -> distancia : 20.5
                        snapshot.child("distancia").getValue(Double::class.java)?.toFloat() ?: 0f
                    }
                    valorSensor = valor
                }
            }

            override fun onCancelled(error: DatabaseError) {
                // Manejar error si es necesario
            }
        }
        
        myRef.addValueEventListener(listener)

        onDispose {
            myRef.removeEventListener(listener)
        }
    }

    // INTERFAZ PRINCIPAL
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(titulo, color = PortalGreenS, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = PortalGreenS)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SpaceBlackS
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(SpaceBlackS),
            contentAlignment = Alignment.Center
        ) {
            // Fondo degradado sutil
             Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(colorTema.copy(alpha = 0.15f), SpaceBlackS),
                            radius = 800f
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Tarjeta de visualización
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp)
                        .border(2.dp, colorTema.copy(alpha = 0.5f), RoundedCornerShape(24.dp)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = DarkSurfaceS.copy(alpha = 0.9f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // Icono grande con fondo circular neón
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .background(colorTema.copy(alpha = 0.2f), CircleShape)
                                .border(1.dp, colorTema, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = icono,
                                contentDescription = null,
                                modifier = Modifier.size(50.dp),
                                tint = colorTema
                            )
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Text(
                            text = if (tipoSensor == "aire") "Nivel de CO2" else "Distancia al objeto",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.Gray
                        )
                        
                        Text(
                            text = "%.1f %s".format(valorSensor, unidad),
                            style = MaterialTheme.typography.displayMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Alertas dinámicas usando AppConfig
                        if (tipoSensor == "aire" && valorSensor > AppConfig.limiteCO2) {
                            SuggestionChip(
                                onClick = {},
                                label = { Text("¡ALERTA: Aire Peligroso!", color = Color.White) },
                                colors = SuggestionChipDefaults.suggestionChipColors(
                                    containerColor = Color.Red.copy(alpha = 0.8f)
                                ),
                                border = null
                            )
                        } else if (tipoSensor == "distancia" && valorSensor < AppConfig.limiteDistancia) {
                             SuggestionChip(
                                onClick = {},
                                label = { Text("¡ALERTA: Objeto Cercano!", color = Color.White) },
                                colors = SuggestionChipDefaults.suggestionChipColors(
                                    containerColor = Color.Red.copy(alpha = 0.8f)
                                ),
                                border = null
                            )
                        } else {
                            SuggestionChip(
                                onClick = {},
                                label = { Text("Estado: Normal", color = SpaceBlackS) },
                                colors = SuggestionChipDefaults.suggestionChipColors(
                                    containerColor = PortalGreenS
                                ),
                                border = null
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Control de encendido/apagado
                Button(
                    onClick = { encendido = !encendido },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (encendido) Color.Red.copy(alpha = 0.8f) else PortalGreenS
                    )
                ) {
                    Text(
                        text = if (encendido) "DETENER MONITORIZACIÓN" else "INICIAR MONITORIZACIÓN",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (encendido) Color.White else SpaceBlackS
                    )
                }
            }
        }
    }
}