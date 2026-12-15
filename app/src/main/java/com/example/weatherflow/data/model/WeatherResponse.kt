package com.example.weatherflow.data.model

import com.google.gson.annotations.SerializedName


 // Root data model representing the JSON response from OpenWeatherMap API.

data class WeatherResponse(
    @SerializedName("name")
    val cityName: String?,

    @SerializedName("sys")
    val sys: SysDto?,

    @SerializedName("main")
    val main: MainDto?,

    @SerializedName("weather")
    val weather: List<WeatherDto>?,

    @SerializedName("wind")
    val wind: WindDto?
)

data class SysDto(
    @SerializedName("country")
    val country: String?
)

data class MainDto(
    @SerializedName("temp")
    val temp: Double?,

    @SerializedName("feels_like")
    val feelsLike: Double?,

    @SerializedName("humidity")
    val humidity: Int?,

    @SerializedName("pressure")
    val pressure: Int?
)

data class WeatherDto(
    @SerializedName("id")
    val id: Int?,

    @SerializedName("main")
    val mainCondition: String?,

    @SerializedName("description")
    val description: String?,

    @SerializedName("icon")
    val icon: String?
)

data class WindDto(
    @SerializedName("speed")
    val speed: Double?
)
