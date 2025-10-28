package com.example.iot

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.iot.ui.pantallas.LoginScreen
import com.example.iot.ui.pantallas.RegistroScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun Navegacion(auth: FirebaseAuth) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                auth = auth,
                onLoginSuccess = { navController.navigate("sensores") },
                onRegisterClick = { navController.navigate("registro") }
            )
        }
        composable("registro") {
            RegistroScreen(
                auth = auth,
                onRegisterSuccess = {
                    navController.navigate("sensores") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onBackToLogin = { navController.popBackStack() }
            )
        }
        composable("sensores") {
            Sensores(
                onBackClick = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
    }
}