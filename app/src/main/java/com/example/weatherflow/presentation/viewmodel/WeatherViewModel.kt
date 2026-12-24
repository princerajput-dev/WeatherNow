package com.example.weatherflow.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherflow.data.local.WeatherPreferences
import com.example.weatherflow.data.model.toAirQualityInfo
import com.example.weatherflow.data.repository.WeatherRepository
import com.example.weatherflow.presentation.state.WeatherUiState
import com.example.weatherflow.presentation.ui.components.AirQualityInfo
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WeatherViewModel(application: Application) : AndroidViewModel(application) {

    // Track the current city pager index
    private val _selectedPageIndex = MutableStateFlow(0)
    val selectedPageIndex: StateFlow<Int> = _selectedPageIndex.asStateFlow()

    // Called whenever the user swipes to a new city card.
    fun onPageChanged(index: Int, cityName: String) {
        _selectedPageIndex.value = index
        fetchWeather(cityName)
    }

    private val preferences = WeatherPreferences(application)
    private val repository = WeatherRepository()

    // Expose saved cities as a StateFlow so UI can observe it live
    val savedCities: StateFlow<Set<String>> = preferences.savedCitiesFlow
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = setOf("New Delhi")
        )

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    // Map of cityName -> WeatherResponse for all saved cities
    private val _citiesWeatherMap = MutableStateFlow<Map<String, com.example.weatherflow.data.model.WeatherResponse>>(emptyMap())
    val citiesWeatherMap: StateFlow<Map<String, com.example.weatherflow.data.model.WeatherResponse>> = _citiesWeatherMap.asStateFlow()

    init {
        // Automatically load the last saved city (or "New Delhi" on first install) on app startup!
        viewModelScope.launch {
            val savedCity = preferences.lastCityFlow.first()
            fetchWeather(savedCity)
            fetchAllSavedCitiesWeather()
        }
    }

    fun fetchAllSavedCitiesWeather() {
        viewModelScope.launch {
            val cities = preferences.savedCitiesFlow.first()
            val currentMap = _citiesWeatherMap.value.toMutableMap()
            cities.forEach { city ->
                val result = repository.getWeather(city)
                result.onSuccess { weather ->
                    currentMap[city] = weather
                }
            }
            _citiesWeatherMap.value = currentMap
        }
    }

    fun fetchWeather(cityName: String) {
        if (cityName.isBlank()) return

        _uiState.value = WeatherUiState.Loading

        viewModelScope.launch {
            // Save city to DataStore
            preferences.saveLastCity(cityName)

            val weatherResult = repository.getWeather(cityName)
            val forecastResult = repository.getForecast(cityName)

            weatherResult.onSuccess { weatherResponse ->
                val forecastItems = forecastResult.getOrNull()?.list ?: emptyList()

                // Fetch live Air Pollution data via OpenWeatherMap using city coordinates
                var airQualityInfo = AirQualityInfo()
                val lat = weatherResponse.coord?.lat
                val lon = weatherResponse.coord?.lon
                if (lat != null && lon != null) {
                    val airPollutionResult = repository.getAirPollution(lat, lon)
                    airPollutionResult.onSuccess { airPollutionResponse ->
                        airQualityInfo = airPollutionResponse.toAirQualityInfo()
                    }
                }

                _uiState.value = WeatherUiState.Success(
                    weather = weatherResponse,
                    forecastResponse = forecastItems,
                    airQualityInfo = airQualityInfo
                )

                // Store in citiesWeatherMap for Manage Cities screen
                val updatedMap = _citiesWeatherMap.value.toMutableMap()
                updatedMap[cityName] = weatherResponse
                _citiesWeatherMap.value = updatedMap
            }.onFailure { exception ->
                _uiState.value = WeatherUiState.Error(
                    exception.localizedMessage ?: "An unexpected error occurred."
                )
            }
        }
    }

    // Function to delete a city from saved list
    fun removeCity(cityName: String) {
        viewModelScope.launch {
            preferences.removedCity(cityName)
        }
    }
}
