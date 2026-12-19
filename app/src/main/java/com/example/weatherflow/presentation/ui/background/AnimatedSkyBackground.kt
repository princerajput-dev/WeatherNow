package com.example.weatherflow.presentation.ui.background

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

//@Composable
//fun AnimatedSkyBackground(
//    condition: String = "",
//    isNight: Boolean = false,
//    modifier: Modifier = Modifier,
//    content: @Composable () -> Unit
//) {
//    val infiniteTransition = rememberInfiniteTransition(label = "skyAnimation")
//
//    val offsetAnimation by infiniteTransition.animateFloat(
//        initialValue = 0f,
//        targetValue = 800f,
//        animationSpec = infiniteRepeatable(
//            animation = tween(durationMillis = 10000, easing = LinearEasing),
//            repeatMode = RepeatMode.Reverse
//        ),
//        label = "gradientOffset"
//    )
//
//    // Dynamic gradient colors based on Day/Night state & Weather condition
//    val colors = when {
//        isNight -> {
//            // Deep Midnight Blue & Navy Night Gradient
//            listOf(Color(0xFF0B132B), Color(0xFF1C2541), Color(0xFF3A506B))
//        }
//        condition.contains("Rain", ignoreCase = true) || condition.contains("Drizzle", ignoreCase = true) -> {
//            listOf(Color(0xFF2C3E50), Color(0xFF4CA1AF), Color(0xFF2C3E50))
//        }
//        condition.contains("Cloud", ignoreCase = true) || condition.contains("Overcast", ignoreCase = true) -> {
//            listOf(Color(0xFF3A6073), Color(0xFF3A7BD5), Color(0xFF200122))
//        }
//        condition.contains("Clear", ignoreCase = true) || condition.contains("Sun", ignoreCase = true) -> {
//            listOf(Color(0xFF1976D2), Color(0xFF42A5F5), Color(0xFFFFB74D))
//        }
//        else -> { // Default Sky Blue
//            listOf(Color(0xFF1E88E5), Color(0xFF42A5F5), Color(0xFF90CAF9))
//        }
//    }
//
//    val animatedBrush = Brush.linearGradient(
//        colors = colors,
//        start = Offset(x = offsetAnimation, y = 0f),
//        end = Offset(x = offsetAnimation + 400f, y = 1400f)
//    )
//
//
//    Box(
//        modifier = modifier
//            .fillMaxSize()
//            .background(animatedBrush)
//    ) {
//        content()
//    }
//}

// Reusable helper function for Dynamic Weather Colors
fun getWeatherGradientColors(condition: String, isNight: Boolean): List<Color> {
    return when {
        isNight -> listOf(Color(0xFF0B132B), Color(0xFF1C2541), Color(0xFF3A506B))
        condition.contains("Rain", ignoreCase = true) || condition.contains("Drizzle", ignoreCase = true) ->
            listOf(Color(0xFF2C3E50), Color(0xFF4CA1AF), Color(0xFF2C3E50))
        condition.contains("Cloud", ignoreCase = true) || condition.contains("Overcast", ignoreCase = true) ->
            listOf(Color(0xFF3A6073), Color(0xFF3A7BD5), Color(0xFF200122))
        condition.contains("Clear", ignoreCase = true) || condition.contains("Sun", ignoreCase = true) ->
            listOf(Color(0xFF1976D2), Color(0xFF42A5F5), Color(0xFFFFB74D))
        else -> listOf(Color(0xFF1E88E5), Color(0xFF42A5F5), Color(0xFF90CAF9))
    }
}


