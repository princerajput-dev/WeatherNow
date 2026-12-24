package com.example.weatherflow.data.repository

import com.example.weatherflow.BuildConfig
import com.example.weatherflow.data.model.AirPollutionResponse
import com.example.weatherflow.data.model.ForecastResponse
import com.example.weatherflow.data.model.WeatherResponse
import com.example.weatherflow.data.remote.RetrofitClient
import com.example.weatherflow.data.remote.WeatherApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class WeatherRepository(
    private val apiService: WeatherApiService = RetrofitClient.apiService
) {
    suspend fun getWeather(cityName: String): Result<WeatherResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val apiKey = BuildConfig.WEATHER_API_KEY
                val response = apiService.getCurrentWeather(
                    cityName = cityName,
                    apiKey = apiKey
                )
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun getForecast(cityName: String): Result<ForecastResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val apiKey = BuildConfig.WEATHER_API_KEY
                val response = apiService.getForecast(
                    cityName = cityName,
                    apiKey = apiKey
                )
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }

    suspend fun getAirPollution(lat: Double, lon: Double): Result<AirPollutionResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val apiKey = BuildConfig.WEATHER_API_KEY
                val response = apiService.getAirPollution(
                    lat = lat,
                    lon = lon,
                    apiKey = apiKey
                )
                Result.success(response)
            } catch (e: Exception) {
                Result.failure(e)
            }
        }
    }
}
