package com.example.weatherflow.data.model

import com.example.weatherflow.presentation.ui.components.AirQualityInfo
import com.google.gson.annotations.SerializedName

/**
 * Root data model representing JSON response from OpenWeatherMap Air Pollution API
 * GET data/2.5/air_pollution?lat={lat}&lon={lon}&appid={API_KEY}
 */
data class AirPollutionResponse(
    @SerializedName("coord")
    val coord: CoordDto?,

    @SerializedName("list")
    val list: List<AirPollutionItemDto>?
)

data class AirPollutionItemDto(
    @SerializedName("main")
    val main: AirPollutionMainDto?,

    @SerializedName("components")
    val components: AirPollutionComponentsDto?,

    @SerializedName("dt")
    val dt: Long?
)

data class AirPollutionMainDto(
    @SerializedName("aqi")
    val aqiIndex: Int? // 1 = Good, 2 = Fair, 3 = Moderate, 4 = Poor, 5 = Very Poor
)

data class AirPollutionComponentsDto(
    @SerializedName("co") val co: Double?,
    @SerializedName("no2") val no2: Double?,
    @SerializedName("o3") val o3: Double?,
    @SerializedName("so2") val so2: Double?,
    @SerializedName("pm2_5") val pm25: Double?,
    @SerializedName("pm10") val pm10: Double?
)

/**
 * Converts OpenWeatherMap Air Pollution API response to UI model AirQualityInfo.
 * Evaluates multi-pollutant US EPA AQI standards (PM2.5, PM10) aligned with
 * OpenWeatherMap severity bands to match standard weather app indexes.
 */
fun AirPollutionResponse.toAirQualityInfo(): AirQualityInfo {
    val item = list?.firstOrNull()
    val aqiIndex = item?.main?.aqiIndex ?: 2
    val components = item?.components

    val pm25Aqi = components?.pm25?.let { calculateUsaAqiFromPm25(it) } ?: 0
    val pm10Aqi = components?.pm10?.let { calculateUsaAqiFromPm10(it) } ?: 0

    // Take the maximum AQI across pollutants as per EPA standard
    val rawCalculated = maxOf(pm25Aqi, pm10Aqi)

    // Align with OpenWeatherMap AQI severity band (1=Good, 2=Fair, 3=Moderate, 4=Poor, 5=Very Poor)
    val finalAqi: Int = if (rawCalculated > 0) {
        when (aqiIndex) {
            1 -> rawCalculated.coerceIn(1, 50)
            2 -> rawCalculated.coerceIn(51, 100)
            3 -> rawCalculated.coerceIn(101, 150)
            4 -> rawCalculated.coerceIn(151, 200)
            5 -> rawCalculated.coerceAtLeast(201)
            else -> rawCalculated
        }
    } else {
        when (aqiIndex) {
            1 -> 35
            2 -> 75
            3 -> 125
            4 -> 175
            5 -> 250
            else -> 75
        }
    }

    return when {
        finalAqi <= 50 -> AirQualityInfo(
            aqi = finalAqi,
            status = "Good",
            primaryAdvice = "Air quality is satisfactory and poses little or no risk.",
            secondaryAdvice = "Great day for outdoor activities for everyone."
        )
        finalAqi <= 100 -> AirQualityInfo(
            aqi = finalAqi,
            status = "Moderate",
            primaryAdvice = "Air quality is acceptable for most people.",
            secondaryAdvice = "Unusually sensitive people should limit outdoor exertion."
        )
        finalAqi <= 150 -> AirQualityInfo(
            aqi = finalAqi,
            status = "Unhealthy for Sensitive ...",
            primaryAdvice = "Anyone could experience some irritation.",
            secondaryAdvice = "Children and people with respiratory disease should limit outdoor exertion."
        )
        finalAqi <= 200 -> AirQualityInfo(
            aqi = finalAqi,
            status = "Unhealthy",
            primaryAdvice = "Everyone may begin to experience health effects.",
            secondaryAdvice = "Members of sensitive groups may experience more serious health effects."
        )
        else -> AirQualityInfo(
            aqi = finalAqi,
            status = "Very Poor",
            primaryAdvice = "Health warnings of emergency conditions.",
            secondaryAdvice = "Entire population is more likely to be affected. Avoid outdoor activity."
        )
    }
}

/**
 * 2024 US EPA PM2.5 to AQI conversion formula
 */
private fun calculateUsaAqiFromPm25(pm25: Double): Int {
    return when {
        pm25 <= 9.0 -> ((50.0 - 0.0) / (9.0 - 0.0) * pm25).toInt()
        pm25 <= 35.4 -> ((100.0 - 51.0) / (35.4 - 9.1) * (pm25 - 9.1) + 51.0).toInt()
        pm25 <= 55.4 -> ((150.0 - 101.0) / (55.4 - 35.5) * (pm25 - 35.5) + 101.0).toInt()
        pm25 <= 125.4 -> ((200.0 - 151.0) / (125.4 - 55.5) * (pm25 - 55.5) + 151.0).toInt()
        pm25 <= 225.4 -> ((300.0 - 201.0) / (225.4 - 125.5) * (pm25 - 125.5) + 201.0).toInt()
        else -> ((500.0 - 301.0) / (500.0 - 225.5) * (pm25 - 225.5) + 301.0).toInt().coerceAtMost(500)
    }
}

/**
 * US EPA PM10 to AQI conversion formula
 */
private fun calculateUsaAqiFromPm10(pm10: Double): Int {
    return when {
        pm10 <= 54.0 -> ((50.0 - 0.0) / (54.0 - 0.0) * pm10).toInt()
        pm10 <= 154.0 -> ((100.0 - 51.0) / (154.0 - 55.0) * (pm10 - 55.0) + 51.0).toInt()
        pm10 <= 254.0 -> ((150.0 - 101.0) / (254.0 - 155.0) * (pm10 - 155.0) + 101.0).toInt()
        pm10 <= 354.0 -> ((200.0 - 151.0) / (354.0 - 255.0) * (pm10 - 255.0) + 151.0).toInt()
        pm10 <= 424.0 -> ((300.0 - 201.0) / (424.0 - 355.0) * (pm10 - 355.0) + 201.0).toInt()
        else -> ((500.0 - 301.0) / (604.0 - 425.0) * (pm10 - 425.0) + 301.0).toInt().coerceAtMost(500)
    }
}
