package com.example.weatherflow.presentation.state

import com.example.weatherflow.data.model.WeatherResponse

sealed interface WeatherUiState
{
    object Idle : WeatherUiState
    object Loading : WeatherUiState
    data class Success(val weather : WeatherResponse ,
        val forecastResponse: List<com.example.weatherflow.data.model.ForecastItemDto> =emptyList()
    )  : WeatherUiState

    data class Error(val message: String) : WeatherUiState
}