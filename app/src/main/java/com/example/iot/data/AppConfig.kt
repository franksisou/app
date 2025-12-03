package com.example.iot.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

// Objeto Singleton para guardar la configuración en memoria mientras la app está abierta
object AppConfig {
    // Límite para alerta de CO2 (PPM)
    var limiteCO2 by mutableStateOf(600f)
    
    // Límite para alerta de Distancia (cm)
    var limiteDistancia by mutableStateOf(20f)
}