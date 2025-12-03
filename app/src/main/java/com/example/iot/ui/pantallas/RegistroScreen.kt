package com.example.iot.ui.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

// Reutilizamos la paleta Rick y Morty
val PortalGreenR = Color(0xFF97CE4C)
val PortalFluidR = Color(0xFF00B5CC)
val SpaceBlackR = Color(0xFF24282F)
val DarkSurfaceR = Color(0xFF3C3E44)
val RickHairR = Color(0xFFA6EEF6)

@Composable
fun RegistroScreen(
    auth: FirebaseAuth,
    onRegisterSuccess: () -> Unit = {},
    onBackToLogin: () -> Unit = {}
) {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }

    val coroutineScope = rememberCoroutineScope()

    // Fondo Tipo Portal Interdimensional
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SpaceBlackR),
        contentAlignment = Alignment.Center
    ) {
        // Efecto Portal (Gradiente Radial)
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            PortalFluidR.copy(alpha = 0.3f),
                            PortalGreenR.copy(alpha = 0.2f),
                            SpaceBlackR
                        ),
                        radius = 1200f
                    )
                )
        )

        // Tarjeta principal
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp)
                .border(2.dp, Brush.horizontalGradient(listOf(PortalFluidR, PortalGreenR)), RoundedCornerShape(24.dp)),
            elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = DarkSurfaceR.copy(alpha = 0.95f))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                 // Icono superior
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .background(
                            Brush.sweepGradient(listOf(PortalFluidR, PortalGreenR, PortalFluidR)),
                            CircleShape
                        )
                        .padding(3.dp)
                        .clip(CircleShape)
                        .background(SpaceBlackR),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Face,
                        contentDescription = null,
                        modifier = Modifier.size(40.dp),
                        tint = PortalFluidR
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Crear Cuenta",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace,
                    color = RickHairR
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Campo nombre
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre completo", color = PortalFluidR) },
                    leadingIcon = { 
                        Icon(Icons.Default.Person, contentDescription = null, tint = PortalGreenR) 
                    },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                     colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PortalFluidR,
                        unfocusedBorderColor = PortalGreenR,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = PortalFluidR
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Campo email
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Correo electrónico", color = PortalFluidR) },
                    leadingIcon = { 
                        Icon(Icons.Default.Email, contentDescription = null, tint = PortalGreenR) 
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                     colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PortalFluidR,
                        unfocusedBorderColor = PortalGreenR,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = PortalFluidR
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Campo contraseña
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Contraseña", color = PortalFluidR) },
                    leadingIcon = { 
                        Icon(Icons.Default.Lock, contentDescription = null, tint = PortalGreenR) 
                    },
                    trailingIcon = {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = null,
                                tint = PortalFluidR
                            )
                        }
                    },
                    singleLine = true,
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                     colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PortalFluidR,
                        unfocusedBorderColor = PortalGreenR,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = PortalFluidR
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Confirmar contraseña
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("Confirmar contraseña", color = PortalFluidR) },
                    leadingIcon = { 
                        Icon(Icons.Default.Lock, contentDescription = null, tint = PortalGreenR) 
                    },
                    trailingIcon = {
                        IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                            Icon(
                                imageVector = if (confirmPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = null,
                                tint = PortalFluidR
                            )
                        }
                    },
                    singleLine = true,
                    visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                     colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = PortalFluidR,
                        unfocusedBorderColor = PortalGreenR,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = PortalFluidR
                    )
                )

                // Mensaje
                if (mensaje.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = mensaje,
                        color = if (mensaje.contains("éxito") || mensaje.contains("✅")) PortalGreenR
                        else Color.Red,
                        style = MaterialTheme.typography.bodySmall,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                        fontFamily = FontFamily.Monospace
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Botón registrar
                Button(
                    onClick = {
                        if (nombre.isEmpty()) { mensaje = "El nombre es requerido"; return@Button }
                        if (email.isEmpty()) { mensaje = "El email es requerido"; return@Button }
                        if (password.isEmpty()) { mensaje = "La contraseña es requerida"; return@Button }
                        if (password != confirmPassword) { mensaje = "Las contraseñas no coinciden"; return@Button }
                        if (password.length < 6) { mensaje = "La contraseña debe tener al menos 6 caracteres"; return@Button }

                        isLoading = true
                        mensaje = "Creando cuenta..."

                        coroutineScope.launch {
                            auth.createUserWithEmailAndPassword(email, password)
                                .addOnCompleteListener { task ->
                                    if (task.isSuccessful) {
                                        mensaje = "✅ Cuenta creada exitosamente."
                                        onRegisterSuccess()
                                    } else {
                                        task.exception?.message?.let {
                                            mensaje = "❌ Error: $it"
                                        }
                                    }
                                    isLoading = false
                                }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    enabled = !isLoading,
                    colors = ButtonDefaults.buttonColors(containerColor = PortalFluidR)
                ) {
                    if (isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = SpaceBlackR,
                            strokeWidth = 3.dp
                        )
                    } else {
                        Text("REGISTRARSE", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = SpaceBlackR)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Botón volver al login
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "¿Ya tienes cuenta?",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                    TextButton(onClick = onBackToLogin) {
                        Text(
                            text = "Iniciar Sesión",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold,
                            color = PortalGreenR
                        )
                    }
                }
            }
        }
    }
}