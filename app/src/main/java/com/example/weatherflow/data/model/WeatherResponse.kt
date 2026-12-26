package com.example.weatherflow.data.model

import com.google.gson.annotations.SerializedName

/**
 * Root data model representing the JSON response from OpenWeatherMap API.
 */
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
    val wind: WindDto?,

    @SerializedName("coord")
    val coord: CoordDto? = null,

    @SerializedName("dt")
    val dt: Long? = null,

    @SerializedName("timezone")
    val timezone: Int? = null,

    @SerializedName("visibility")
    val visibility: Int? = null
) {
    /**
     * Determines if it is nighttime based on OpenWeatherMap icon code ("01n", "02n", etc.)
     * or by comparing current timestamp (dt) with sunrise and sunset timestamps.
     */
    val isNight: Boolean
        get() {
            val currentIcon = weather?.firstOrNull()?.icon
            if (currentIcon != null && currentIcon.endsWith("n")) {
                return true
            }
            if (dt != null && sys?.sunrise != null && sys?.sunset != null) {
                return dt < sys.sunrise || dt >= sys.sunset
            }
            return false
        }
}

data class SysDto(
    @SerializedName("country")
    val country: String?,

    @SerializedName("sunrise")
    val sunrise: Long? = null,

    @SerializedName("sunset")
    val sunset: Long? = null
)

data class MainDto(
    @SerializedName("temp")
    val temp: Double?,

    @SerializedName("feels_like")
    val feelsLike: Double?,

    @SerializedName("temp_min")
    val tempMin: Double? = null,

    @SerializedName("temp_max")
    val tempMax: Double? = null,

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

data class CoordDto(
    @SerializedName("lat")
    val lat: Double?,

    @SerializedName("lon")
    val lon: Double?
)
