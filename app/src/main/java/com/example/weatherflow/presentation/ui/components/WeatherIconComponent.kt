package com.example.weatherflow.presentation.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun WeatherIconComponent(
    iconCode: String,
    modifier: Modifier = Modifier
) {
    val isNight = iconCode.endsWith("n")

    when {
        // Clear Sky Sun (01d)
        iconCode.startsWith("01") && !isNight -> {
            Icon(
                imageVector = Icons.Default.WbSunny,
                contentDescription = "Sunny",
                tint = Color(0xFFFFD54F),
                modifier = modifier
            )
        }

        // Clear Sky Moon (01n)
        iconCode.startsWith("01") && isNight -> {
            Icon(
                imageVector = Icons.Default.DarkMode,
                contentDescription = "Clear Night",
                tint = Color(0xFFFFE082),
                modifier = modifier
            )
        }

        // Day Clouds with Sun (02d, 03d, 04d) -> Sun + Cloud
        (iconCode.startsWith("02") || iconCode.startsWith("03") || iconCode.startsWith("04")) && !isNight -> {
            Box(
                modifier = modifier,
                contentAlignment = Alignment.Center
            ) {
                // Sun behind Cloud
                Icon(
                    imageVector = Icons.Default.WbSunny,
                    contentDescription = null,
                    tint = Color(0xFFFFD54F),
                    modifier = Modifier
                        .fillMaxSize(0.65f)
                        .align(Alignment.TopEnd)
                        .offset(x = 1.dp, y = (-1).dp)
                )
                // Foreground Cloud
                Icon(
                    imageVector = Icons.Default.Cloud,
                    contentDescription = "Cloudy with Sun",
                    tint = Color.White.copy(alpha = 0.95f),
                    modifier = Modifier
                        .fillMaxSize(0.85f)
                        .align(Alignment.BottomStart)
                )
            }
        }

        // Night Clouds with Moon (02n, 03n, 04n) -> Moon + Cloud
        (iconCode.startsWith("02") || iconCode.startsWith("03") || iconCode.startsWith("04")) && isNight -> {
            Box(
                modifier = modifier,
                contentAlignment = Alignment.Center
            ) {
                // Moon behind Cloud
                Icon(
                    imageVector = Icons.Default.DarkMode,
                    contentDescription = null,
                    tint = Color(0xFFC5CAE9),
                    modifier = Modifier
                        .fillMaxSize(0.65f)
                        .align(Alignment.TopEnd)
                        .offset(x = 1.dp, y = (-1).dp)
                )
                // Foreground Cloud
                Icon(
                    imageVector = Icons.Default.Cloud,
                    contentDescription = "Cloudy with Moon",
                    tint = Color.White.copy(alpha = 0.85f),
                    modifier = Modifier
                        .fillMaxSize(0.85f)
                        .align(Alignment.BottomStart)
                )
            }
        }

        // Rain (09d, 09n, 10d, 10n)
        iconCode.startsWith("09") || iconCode.startsWith("10") -> {
            Icon(
                imageVector = Icons.Default.WaterDrop,
                contentDescription = "Rain",
                tint = Color(0xFF4FC3F7),
                modifier = modifier
            )
        }

        // Thunderstorm (11d, 11n)
        iconCode.startsWith("11") -> {
            Icon(
                imageVector = Icons.Default.Bolt,
                contentDescription = "Thunderstorm",
                tint = Color(0xFFFFEE58),
                modifier = modifier
            )
        }

        // Snow (13d, 13n)
        iconCode.startsWith("13") -> {
            Icon(
                imageVector = Icons.Default.AcUnit,
                contentDescription = "Snow",
                tint = Color(0xFFE0F7FA),
                modifier = modifier
            )
        }

        // Mist / Fog (50d, 50n)
        iconCode.startsWith("50") -> {
            Icon(
                imageVector = Icons.Default.Air,
                contentDescription = "Mist",
                tint = Color.White.copy(alpha = 0.7f),
                modifier = modifier
            )
        }

        // Default Fallback
        else -> {
            Icon(
                imageVector = if (isNight) Icons.Default.DarkMode else Icons.Default.WbSunny,
                contentDescription = "Weather",
                tint = if (isNight) Color(0xFFFFE082) else Color(0xFFFFD54F),
                modifier = modifier
            )
        }
    }
}
