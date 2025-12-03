package com.example.iot.ui.pantallas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Straighten
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Paleta de Colores (Tema Rick y Morty)
val PortalGreenM = Color(0xFF97CE4C)
val PortalFluidM = Color(0xFF00B5CC)
val SpaceBlackM = Color(0xFF24282F)
val DarkSurfaceM = Color(0xFF3C3E44)
val RickHairM = Color(0xFFA6EEF6)

@Composable
fun MenuScreen(
    userEmail: String? = "Usuario",
    onSensorAireClick: () -> Unit = {},
    onSensorDistanciaClick: () -> Unit = {},
    onHistorialClick: () -> Unit = {},
    onPerfilClick: () -> Unit = {},
    onConfigClick: () -> Unit = {},
    onLogoutClick: () -> Unit = {}
) {
    // Fondo Oscuro con Efecto Portal
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SpaceBlackM)
    ) {
        // Gradiente de fondo
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            SpaceBlackM,
                            PortalGreenM.copy(alpha = 0.1f),
                            SpaceBlackM
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Encabezado con Saludo
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(
                            Brush.sweepGradient(listOf(PortalGreenM, PortalFluidM, PortalGreenM)),
                            CircleShape
                        )
                        .padding(2.dp)
                        .clip(CircleShape)
                        .background(DarkSurfaceM),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = userEmail?.firstOrNull()?.uppercase() ?: "U",
                        color = PortalGreenM,
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "Bienvenido,",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                    Text(
                        text = userEmail ?: "Usuario",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = RickHairM
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Panel de Control",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Cuadrícula de Opciones (Dashboard)
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                item {
                    DashboardCard(
                        title = "Aire",
                        icon = Icons.Default.Air,
                        color = PortalGreenM,
                        onClick = onSensorAireClick
                    )
                }
                item {
                    DashboardCard(
                        title = "Distancia",
                        icon = Icons.Default.Straighten,
                        color = PortalFluidM,
                        onClick = onSensorDistanciaClick
                    )
                }
                item {
                    DashboardCard(
                        title = "Historial",
                        icon = Icons.Default.History,
                        color = Color(0xFFE89AC7), // Un rosa suave tipo Beth
                        onClick = onHistorialClick
                    )
                }
                item {
                    DashboardCard(
                        title = "Ajustes",
                        icon = Icons.Default.Settings,
                        color = Color(0xFFF0E14A), // Amarillo Morty
                        onClick = onConfigClick
                    )
                }
                item {
                    DashboardCard(
                        title = "Perfil",
                        icon = Icons.Default.Person,
                        color = Color.White,
                        onClick = onPerfilClick
                    )
                }
            }

            // Botón Salir
            OutlinedButton(
                onClick = onLogoutClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color.Red,
                    containerColor = DarkSurfaceM
                ),
                border = BorderStroke(1.dp, Color.Red.copy(alpha = 0.5f))
            ) {
                Icon(Icons.Default.ExitToApp, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Cerrar Sesión")
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardCard(
    title: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .height(130.dp)
            .fillMaxWidth()
            .border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(20.dp)),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = DarkSurfaceM.copy(alpha = 0.8f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            // Icono Brillante
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(color.copy(alpha = 0.2f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.size(24.dp),
                    tint = color
                )
            }
            
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}