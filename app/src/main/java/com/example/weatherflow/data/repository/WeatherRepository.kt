package com.example.weatherflow.data.repository

import com.example.weatherflow.BuildConfig
import com.example.weatherflow.data.model.WeatherResponse
import com.example.weatherflow.data.remote.RetrofitClient
import com.example.weatherflow.data.remote.WeatherApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Retrofit

class WeatherRepository(
    private val apiService: WeatherApiService = RetrofitClient.apiService
)
{
    suspend fun getWeather(cityName : String) : Result<WeatherResponse>
    {
        //Temporarily shifts execution off the Main UI Thread to an I/O
        return withContext(Dispatchers.IO)
        {
            try {
                //Safely fetches your secret key
                val apiKey = BuildConfig.WEATHER_API_KEY
                val response = apiService.getCurrentWeather(
                    cityName = cityName ,
                    apiKey = apiKey
                )
                //Returns the parsed WeatherResponse wrapped in a success container.
                Result.success(response)
            }
            catch (
                e : Exception
            )
            {
                //Catches network errors (e.g. invalid city name, offline network) and
                // returns the exception wrapped cleanly.
                Result.failure(e)
            }
        }
    }
}