package com.example.weatherflow.data.model

import com.google.gson.annotations.SerializedName

data class ForecastResponse(
    @SerializedName("list")
    val list: List<ForecastItemDto>?
)

data class ForecastItemDto(
    @SerializedName("dt_txt")
    val dtTxt: String?,
    @SerializedName("main")
    val main: MainDto?,
    @SerializedName("weather")
    val weather: List<WeatherDto>?
)