package com.example.iot

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.iot.ui.pantallas.ConfiguracionScreen
import com.example.iot.ui.pantallas.HistorialScreen
import com.example.iot.ui.pantallas.LoginScreen
import com.example.iot.ui.pantallas.MenuScreen
import com.example.iot.ui.pantallas.PerfilScreen
import com.example.iot.ui.pantallas.RegistroScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun Navegacion(auth: FirebaseAuth) {
    val navController = rememberNavController()
    
    // Determinar destino inicial basado en si ya hay usuario logueado
    val startDestination = if (auth.currentUser != null) "menu" else "login"

    NavHost(navController = navController, startDestination = startDestination) {
        // Pantalla Login
        composable("login") {
            LoginScreen(
                auth = auth,
                onLoginSuccess = { 
                    navController.navigate("menu") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onRegisterClick = { navController.navigate("registro") }
            )
        }
        
        // Pantalla Registro
        composable("registro") {
            RegistroScreen(
                auth = auth,
                onRegisterSuccess = {
                    navController.navigate("menu") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onBackToLogin = { navController.popBackStack() }
            )
        }
        
        // Pantalla Menú Principal
        composable("menu") {
            val userEmail = auth.currentUser?.email
            MenuScreen(
                userEmail = userEmail,
                onSensorAireClick = { navController.navigate("sensores/aire") },
                onSensorDistanciaClick = { navController.navigate("sensores/distancia") },
                onHistorialClick = { navController.navigate("historial") },
                onConfigClick = { navController.navigate("configuracion") },
                onPerfilClick = { navController.navigate("perfil") },
                onLogoutClick = {
                    auth.signOut()
                    navController.navigate("login") {
                        popUpTo("menu") { inclusive = true }
                    }
                }
            )
        }
        
        // Pantalla Sensores (con argumento)
        composable(
            route = "sensores/{tipo}",
            arguments = listOf(navArgument("tipo") { type = NavType.StringType })
        ) { backStackEntry ->
            val tipo = backStackEntry.arguments?.getString("tipo") ?: "aire"
            Sensores(
                tipoSensor = tipo,
                onBackClick = { navController.popBackStack() }
            )
        }

        // Pantalla Historial
        composable("historial") {
            HistorialScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        // Pantalla Configuración
        composable("configuracion") {
            ConfiguracionScreen(
                onBackClick = { navController.popBackStack() }
            )
        }

        // Pantalla Perfil
        composable("perfil") {
            PerfilScreen(
                auth = auth,
                onBackClick = { navController.popBackStack() },
                onLogoutClick = {
                    auth.signOut()
                    navController.navigate("login") {
                        popUpTo("menu") { inclusive = true }
                    }
                }
            )
        }
    }
}