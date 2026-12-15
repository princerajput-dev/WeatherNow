package com.example.weatherflow.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherflow.data.model.WeatherResponse
import com.example.weatherflow.data.repository.WeatherRepository
import com.example.weatherflow.presentation.state.WeatherUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val repository: WeatherRepository = WeatherRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    fun fetchWeather(cityName: String) {
        if (cityName.isBlank()) return

        _uiState.value = WeatherUiState.Loading

        viewModelScope.launch {
            val result = repository.getWeather(cityName)
            result.onSuccess { weatherResponse ->
                _uiState.value = WeatherUiState.Success(weatherResponse)
            }.onFailure { exception ->
                _uiState.value = WeatherUiState.Error(
                    exception.localizedMessage ?: "An unexpected error occurred."
                )
            }
        }
    }
}