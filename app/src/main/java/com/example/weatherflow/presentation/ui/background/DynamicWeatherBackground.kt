package com.example.weatherflow.presentation.ui.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.weatherflow.R

@Composable
fun DynamicWeatherBackground(
    condition: String = "",
    isNight: Boolean = false,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    // Select WebP Image resource based on condition and day/night state
    val imageResId = when {
        isNight && (condition.contains("Cloud", ignoreCase = true) || condition.contains("Overcast", ignoreCase = true)) -> R.drawable.bg_cloudy_night
        isNight -> R.drawable.bg_clear_night
        condition.contains("Rain", ignoreCase = true) || condition.contains("Drizzle", ignoreCase = true) -> R.drawable.bg_rainny
        condition.contains("Snow", ignoreCase = true) -> R.drawable.bg_snowy
        condition.contains("Mist", ignoreCase = true) || condition.contains("Fog", ignoreCase = true) || condition.contains("Haze", ignoreCase = true) -> R.drawable.bg_misty
        condition.contains("Cloud", ignoreCase = true) || condition.contains("Overcast", ignoreCase = true) -> R.drawable.bg_cloudy_day
        condition.contains("Clear", ignoreCase = true) || condition.contains("Sun", ignoreCase = true) -> R.drawable.bg_sunny
        else -> R.drawable.bg_clear_day
    }

    Box(modifier = modifier.fillMaxSize()) {
        // HD Dynamic WebP Background Image
        Image(
            painter = painterResource(id = imageResId),
            contentDescription = "Weather Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Main Weather Cards Content
        content()
    }
}