package com.example.weatherflow.presentation.state

import android.os.Message
import com.example.weatherflow.data.model.WeatherResponse

sealed interface WeatherUiState
{
    object Idle : WeatherUiState
    object Loading : WeatherUiState
    data class Success(val weather : WeatherResponse) : WeatherUiState


    data class Error(val message: String) : WeatherUiState
}