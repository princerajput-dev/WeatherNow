package com.example.weatherflow.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.Compress
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Thermostat
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.weatherflow.data.model.ForecastItemDto
import com.example.weatherflow.presentation.state.WeatherUiState
import com.example.weatherflow.presentation.ui.background.DynamicWeatherBackground
import com.example.weatherflow.presentation.ui.components.AirQualityCard
import com.example.weatherflow.presentation.ui.components.MoonDetailsCard
import com.example.weatherflow.presentation.ui.components.SunDetailsCard
import com.example.weatherflow.presentation.ui.components.WeatherDetailCard
import com.example.weatherflow.presentation.ui.components.WeatherHeaderComponent
import com.example.weatherflow.presentation.viewmodel.WeatherViewModel
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel,
    onOpenManageCities: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val savedCities by viewModel.savedCities.collectAsState()
    val citiesList = savedCities.toList()

    val pagerState = rememberPagerState(pageCount = { citiesList.size })

    LaunchedEffect(pagerState.currentPage) {
        if (citiesList.isNotEmpty()) {
            val activeCity = citiesList[pagerState.currentPage]
            viewModel.onPageChanged(pagerState.currentPage, activeCity)
        }
    }

    val currentCondition = when (val state = uiState) {
        is WeatherUiState.Success -> state.weather.weather?.firstOrNull()?.mainCondition ?: "Clear"
        else -> ""
    }

    val isNight = when (val state = uiState) {
        is WeatherUiState.Success -> state.weather.isNight
        else -> false
    }

    DynamicWeatherBackground(
        condition = currentCondition,
        isNight = isNight,
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            // ── Top Bar: City Name + Pagination Dots + Menu Icon (≡+) ──
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    val activeCity =
                        if (citiesList.isNotEmpty() && pagerState.currentPage in citiesList.indices) {
                            citiesList[pagerState.currentPage]
                        } else {
                            "Weather"
                        }

                    Text(
                        text = activeCity,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    PaginationDotsComponents(
                        totalDots = citiesList.size,
                        selectedIndex = pagerState.currentPage
                    )
                }

                IconButton(onClick = onOpenManageCities) {
                    Icon(
                        imageVector = Icons.Default.Menu,
                        contentDescription = "Manage Cities",
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // ── Horizontal Pager (Swipe between cities) ──
            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) { _ ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    when (val state = uiState) {
                        is WeatherUiState.Idle -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "🔍 Tap the menu icon (≡+) top right to manage cities",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.White
                                )
                            }
                        }

                        is WeatherUiState.Loading -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(color = Color.White)
                            }
                        }

                        is WeatherUiState.Success -> {
                            val weather = state.weather
                            val temp = weather.main?.temp?.let { "${it.toInt()}°" } ?: "N/A"
                            val condition = weather.weather?.firstOrNull()?.mainCondition ?: "Clear"
                            val humidity = weather.main?.humidity?.let { "$it%" } ?: "N/A"
                            val windSpeed = weather.wind?.speed?.let { "$it m/s" } ?: "N/A"
                            val pressure = weather.main?.pressure?.let { "$it hPa" } ?: "N/A"
                            val visibilityKm =
                                weather.visibility?.let { "${it / 1000} km" } ?: "10 km"
                            val uvIndex = if (condition.contains(
                                    "Sun",
                                    ignoreCase = true
                                ) || condition.contains("Clear", ignoreCase = true)
                            ) "5 Moderate" else "2 Low"

                            val maxTemp = weather.main?.tempMax?.let { "${it.toInt()}°" }
                                ?: state.forecastResponse.firstOrNull()?.main?.tempMax?.let { "${it.toInt()}°" }
                            val minTemp = weather.main?.tempMin?.let { "${it.toInt()}°" }
                                ?: state.forecastResponse.firstOrNull()?.main?.tempMin?.let { "${it.toInt()}°" }

                            // Header Display
                            WeatherHeaderComponent(
                                temperature = temp,
                                condition = condition,
                                maxTemp = maxTemp,
                                minTemp = minTemp
                            )

                            Spacer(modifier = Modifier.height(20.dp))

                            // ── Air Quality Card (Top Card) ──
                            AirQualityCard(airQualityInfo = state.airQualityInfo)

                            Spacer(modifier = Modifier.height(16.dp))

                            // Detail Cards Grid (6 Cards)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                WeatherDetailCard(
                                    label = "UV Index",
                                    value = uvIndex,
                                    icon = Icons.Default.WbSunny,
                                    modifier = Modifier.weight(1f)
                                )
                                WeatherDetailCard(
                                    label = "Feels Like",
                                    value = weather.main?.feelsLike?.let { "${it.toInt()}°" }
                                        ?: "N/A",
                                    icon = Icons.Default.Thermostat,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                WeatherDetailCard(
                                    label = "Humidity",
                                    value = humidity,
                                    icon = Icons.Default.WaterDrop,
                                    modifier = Modifier.weight(1f)
                                )
                                WeatherDetailCard(
                                    label = "NNE Wind",
                                    value = windSpeed,
                                    icon = Icons.Default.Air,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                WeatherDetailCard(
                                    label = "Air Pressure",
                                    value = pressure,
                                    icon = Icons.Default.Compress,
                                    modifier = Modifier.weight(1f)
                                )
                                WeatherDetailCard(
                                    label = "Visibility",
                                    value = visibilityKm,
                                    icon = Icons.Default.Visibility,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // ── Dynamic Hourly Forecast Card ──
                            val hourlyItems =
                                state.forecastResponse.take(8).mapIndexed { index, item ->
                                    val timeStr = formatHourlyTime(item.dtTxt, index)
                                    val tempStr = item.main?.temp?.let { "${it.toInt()}°" } ?: "N/A"
                                    val iconCode = item.weather?.firstOrNull()?.icon ?: "01d"
                                    HourlyItem(
                                        time = timeStr,
                                        iconCode = iconCode,
                                        temperature = tempStr
                                    )
                                }

                            HourlyForecastCard(hourlyList = hourlyItems)

                            Spacer(modifier = Modifier.height(12.dp))

                            // ── Dynamic Multi-Day Forecast Card ──
                            val dynamicDailyList = parseDailyForecast(state.forecastResponse)
                            if (dynamicDailyList.isNotEmpty()) {
                                DailyForecastCard(dailyList = dynamicDailyList)
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // ── Sunrise & Sunset Card ──
                            val sunriseFormatted = formatSunTime(weather.sys?.sunrise)
                            val sunsetFormatted = formatSunTime(weather.sys?.sunset)

                            val currentDt = weather.dt ?: (System.currentTimeMillis() / 1000L)
                            val sunrise = weather.sys?.sunrise ?: 0L
                            val sunset = weather.sys?.sunset ?: 0L
                            val sunProgress = if (sunset > sunrise) {
                                ((currentDt - sunrise).toFloat() / (sunset - sunrise).toFloat()).coerceIn(0f, 1f)
                            } else {
                                0.5f
                            }

                            SunDetailsCard(
                                sunriseTime = sunriseFormatted,
                                sunsetTime = sunsetFormatted,
                                progress = sunProgress,
                                isNight = weather.isNight
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            // ── Moon Details Card ──
                            val cityTimestamp = (weather.dt ?: (System.currentTimeMillis() / 1000L)) + (weather.timezone ?: 0)
                            val moonPhase = calculateMoonPhase(cityTimestamp)
                            val moonsetFormatted = calculateMoonset(weather.sys?.sunrise)
                            val moonriseFormatted = calculateMoonrise(weather.sys?.sunset)

                            val lunarCycleSeconds = 2551443.0
                            val knownNewMoonEpoch = 1640995200.0
                            val dt = cityTimestamp.toDouble()
                            val phaseFraction = ((dt - knownNewMoonEpoch) % lunarCycleSeconds) / lunarCycleSeconds
                            val normalizedPhase = if (phaseFraction < 0) phaseFraction + 1.0 else phaseFraction
                            val illuminationPercent = ((1.0 - kotlin.math.cos(normalizedPhase * 2 * Math.PI)) / 2.0 * 100).toInt().coerceIn(0, 100)
                            val moonProg = illuminationPercent / 100f

                            MoonDetailsCard(
                                moonPhase = moonPhase,
                                moonset = moonsetFormatted,
                                moonrise = moonriseFormatted,
                                illumination = illuminationPercent,
                                moonProgress = moonProg
                            )

                            Spacer(modifier = Modifier.height(24.dp))
                        }

                        is WeatherUiState.Error -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "⚠️ ${state.message}",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color.Yellow
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Helper: Format Hourly Time
private fun formatHourlyTime(dtTxt: String?, index: Int): String {
    if (index == 0) return "Now"
    val timePart = dtTxt?.substringAfter(" ")?.take(5) ?: return ""
    val parts = timePart.split(":")
    if (parts.size != 2) return timePart
    val hour24 = parts[0].toIntOrNull() ?: return timePart
    val minute = parts[1]

    val (hour12, amPm) = when {
        hour24 == 0 -> Pair(12, "am")
        hour24 == 12 -> Pair(12, "pm")
        hour24 > 12 -> Pair(hour24 - 12, "pm")
        else -> Pair(hour24, "am")
    }
    return "$hour12:$minute $amPm"
}

// Helper: Parse Daily Forecast from 3-hour forecast list
private fun parseDailyForecast(forecastList: List<ForecastItemDto>): List<DailyItem> {
    val groupedByDate = forecastList.groupBy { it.dtTxt?.substringBefore(" ") ?: "" }
    val dailyItems = mutableListOf<DailyItem>()
    var count = 0

    for (entry in groupedByDate.entries) {
        val dateStr = entry.key
        val items = entry.value
        if (dateStr.isBlank()) continue

        val high = items.maxOfOrNull { it.main?.temp ?: 0.0 }?.toInt() ?: 0
        val low = items.minOfOrNull { it.main?.temp ?: 0.0 }?.toInt() ?: 0
        val middleItem = items.getOrNull(items.size / 2) ?: items.first()
        val condition = middleItem.weather?.firstOrNull()?.mainCondition ?: "Clear"
        val iconCode = middleItem.weather?.firstOrNull()?.icon ?: "01d"

        val parts = dateStr.split("-")
        val formattedDate = if (parts.size == 3) "${parts[1]}/${parts[2]}" else dateStr

        val dayName = when (count) {
            0 -> "Today"
            1 -> "Tomorrow"
            else -> {
                try {
                    val localDate = LocalDate.parse(dateStr)
                    localDate.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.ENGLISH)
                } catch (_: Exception) {
                    "Day ${count + 1}"
                }
            }
        }

        dailyItems.add(
            DailyItem(
                dayName = dayName,
                date = formattedDate,
                condition = condition,
                iconCode = iconCode,
                highTemp = high,
                lowTemp = low
            )
        )
        count++
    }
    return dailyItems
}

// Helper: Format Unix timestamp (seconds) into "h:mm a"
private fun formatSunTime(epochSeconds: Long?): String {
    if (epochSeconds == null || epochSeconds == 0L) return "--"
    return try {
        val instant = java.time.Instant.ofEpochSecond(epochSeconds)
        val formatter = java.time.format.DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH)
            .withZone(java.time.ZoneId.systemDefault())
        formatter.format(instant).lowercase(Locale.ENGLISH)
    } catch (_: Exception) {
        "--"
    }
}

private fun calculateMoonPhase(epochSeconds: Long?): String {
    if (epochSeconds == null) return "Full Moon"
    val lunarCycleSeconds = 2551443.0
    val knownNewMoonEpoch = 1640995200.0 // Jan 1, 2022 New Moon
    val phaseFraction = ((epochSeconds - knownNewMoonEpoch) % lunarCycleSeconds) / lunarCycleSeconds
    val normalized = if (phaseFraction < 0) phaseFraction + 1.0 else phaseFraction

    return when {
        normalized < 0.03 || normalized > 0.97 -> "New Moon"
        normalized < 0.22 -> "Waxing Crescent"
        normalized < 0.28 -> "First Quarter"
        normalized < 0.47 -> "Waxing Gibbous"
        normalized < 0.53 -> "Full Moon"
        normalized < 0.72 -> "Waning Gibbous"
        normalized < 0.78 -> "Third Quarter"
        else -> "Waning Crescent"
    }
}

private fun calculateMoonrise(sunsetSeconds: Long?): String {
    if (sunsetSeconds == null || sunsetSeconds == 0L) return "5:39 pm"
    return formatSunTime(sunsetSeconds + 4200L)
}

private fun calculateMoonset(sunriseSeconds: Long?): String {
    if (sunriseSeconds == null || sunriseSeconds == 0L) return "7:39 am"
    return formatSunTime(sunriseSeconds - 3600L)
}


