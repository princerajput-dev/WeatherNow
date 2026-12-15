package com.example.weatherflow.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

 import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.weatherflow.presentation.state.WeatherUiState
import com.example.weatherflow.presentation.ui.components.AnimatedSkyBackground
import com.example.weatherflow.presentation.ui.components.SearchBarComponent
import com.example.weatherflow.presentation.ui.components.WeatherDetailCard
import com.example.weatherflow.presentation.ui.components.WeatherHeaderComponent
import com.example.weatherflow.presentation.viewmodel.WeatherViewModel

@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()

    val currentCondition = when (val state = uiState) {
        is WeatherUiState.Success -> state.weather.weather?.firstOrNull()?.mainCondition ?: "Clear"
        else -> ""
    }

    AnimatedSkyBackground(
        condition = currentCondition,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            // City Search Bar
            SearchBarComponent(
                onSearch = { cityName ->
                    viewModel.fetchWeather(cityName)
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // UI State Handling using Kotlin `when`
            when (val state = uiState) {
                is WeatherUiState.Idle -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "🔍 Type a city name above to check weather",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White
                        )
                    }
                }

                is WeatherUiState.Loading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Color.White)
                    }
                }

                is WeatherUiState.Success -> {
                    val weather = state.weather
                    val cityName = weather.cityName ?: "Unknown"
                    val country = weather.sys?.country ?: ""
                    val temp = weather.main?.temp?.let { "${it.toInt()}°" } ?: "N/A"
                    val condition = weather.weather?.firstOrNull()?.mainCondition ?: "Clear"
                    val humidity = weather.main?.humidity?.let { "$it%" } ?: "N/A"
                    val windSpeed = weather.wind?.speed?.let { "$it m/s" } ?: "N/A"
                    val pressure = weather.main?.pressure?.let { "$it hPa" } ?: "N/A"

                    // Header Display
                    WeatherHeaderComponent(
                        cityName = cityName,
                        country = country,
                        temperature = temp,
                        condition = condition
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Detail Cards Grid
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        WeatherDetailCard(
                            label = "Humidity",
                            value = humidity,
                            modifier = Modifier.weight(1f)
                        )
                        WeatherDetailCard(
                            label = "Wind Speed",
                            value = windSpeed,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        WeatherDetailCard(
                            label = "Air Pressure",
                            value = pressure,
                            modifier = Modifier.weight(1f)
                        )
                        WeatherDetailCard(
                            label = "Feels Like",
                            value = weather.main?.feelsLike?.let { "${it.toInt()}°" } ?: "N/A",
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                is WeatherUiState.Error -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "⚠️ ${state.message}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.Yellow
                        )
                    }
                }
            }
        }
    }
}
