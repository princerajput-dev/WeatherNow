package com.example.weatherflow.presentation.state

import com.example.weatherflow.data.model.ForecastItemDto
import com.example.weatherflow.data.model.WeatherResponse
import com.example.weatherflow.presentation.ui.components.AirQualityInfo

sealed interface WeatherUiState {
    object Idle : WeatherUiState
    object Loading : WeatherUiState
    data class Success(
        val weather: WeatherResponse,
        val forecastResponse: List<ForecastItemDto> = emptyList(),
        val airQualityInfo: AirQualityInfo = AirQualityInfo()
    ) : WeatherUiState

    data class Error(val message: String) : WeatherUiState
}