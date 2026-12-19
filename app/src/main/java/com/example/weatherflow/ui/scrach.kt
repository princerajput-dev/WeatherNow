 // ignore this file



//package com.example.weatherflow.presentation.ui
//
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.Spacer
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.navigationBarsPadding
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.statusBarsPadding
//import androidx.compose.foundation.pager.HorizontalPager
//import androidx.compose.foundation.pager.rememberPagerState
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Menu
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.material3.MaterialTheme
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.LaunchedEffect
//import androidx.compose.runtime.collectAsState
//import androidx.compose.runtime.getValue
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.unit.dp
//import com.example.weatherflow.presentation.state.WeatherUiState
//import com.example.weatherflow.presentation.ui.background.AnimatedSkyBackground
//import com.example.weatherflow.presentation.ui.components.WeatherDetailCard
//import com.example.weatherflow.presentation.ui.components.WeatherHeaderComponent
//import com.example.weatherflow.presentation.viewmodel.WeatherViewModel
//
//@Composable
//fun WeatherScreen(
//    viewModel: WeatherViewModel,
//    onOpenManageCities: () -> Unit,
//    modifier: Modifier = Modifier
//) {
//    val uiState by viewModel.uiState.collectAsState()
//    val savedCities by viewModel.savedCities.collectAsState()
//    val citiesList = savedCities.toList()
//
//    val pagerState = rememberPagerState(pageCount = { citiesList.size })
//
//    LaunchedEffect(pagerState.currentPage) {
//        if (citiesList.isNotEmpty()) {
//            val activeCity = citiesList[pagerState.currentPage]
//            viewModel.onPageChanged(pagerState.currentPage, activeCity)
//        }
//    }
//
//    val currentCondition = when (val state = uiState) {
//        is WeatherUiState.Success -> state.weather.weather?.firstOrNull()?.mainCondition ?: "Clear"
//        else -> ""
//    }
//
//    val isNight = when (val state = uiState) {
//        is WeatherUiState.Success -> state.weather.isNight
//        else -> false
//    }
//
//    AnimatedSkyBackground(
//        condition = currentCondition,
//        isNight = isNight,
//        modifier = modifier.fillMaxSize()
//    ) {
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .statusBarsPadding()
//                .navigationBarsPadding()
//                .padding(16.dp)
//        ) {
//            // ── Top Bar: City Name + Pagination Dots + Menu Icon (≡+) ──
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween,
//                verticalAlignment = Alignment.CenterVertically
//            ) {
//                Column {
//                    val activeCity = if (citiesList.isNotEmpty() && pagerState.currentPage in citiesList.indices) {
//                        citiesList[pagerState.currentPage]
//                    } else {
//                        "Weather"
//                    }
//
//                    Text(
//                        text = activeCity,
//                        style = MaterialTheme.typography.titleLarge,
//                        fontWeight = FontWeight.Bold,
//                        color = Color.White
//                    )
//                    Spacer(modifier = Modifier.height(4.dp))
//                    PaginationDotsComponents(
//                        totalDots = citiesList.size,
//                        selectedIndex = pagerState.currentPage
//                    )
//                }
//
//                IconButton(onClick = onOpenManageCities) {
//                    Icon(
//                        imageVector = Icons.Default.Menu,
//                        contentDescription = "Manage Cities",
//                        tint = Color.White
//                    )
//                }
//            }
//
//            Spacer(modifier = Modifier.height(16.dp))
//
//            // ── Horizontal Pager (Swipe between cities) ──
//            HorizontalPager(
//                state = pagerState,
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .weight(1f)
//            ) { _ ->
//                Column(
//                    modifier = Modifier
//                        .fillMaxSize()
//                        .verticalScroll(rememberScrollState())
//                        .padding(horizontal = 16.dp),
//                    horizontalAlignment = Alignment.CenterHorizontally
//                ) {
//                    when (val state = uiState) {
//                        is WeatherUiState.Idle -> {
//                            Box(
//                                modifier = Modifier
//                                    .fillMaxWidth()
//                                    .height(200.dp),
//                                contentAlignment = Alignment.Center
//                            ) {
//                                Text(
//                                    text = "🔍 Tap the menu icon (≡+) top right to manage cities",
//                                    style = MaterialTheme.typography.bodyLarge,
//                                    color = Color.White
//                                )
//                            }
//                        }
//
//                        is WeatherUiState.Loading -> {
//                            Box(
//                                modifier = Modifier
//                                    .fillMaxWidth()
//                                    .height(200.dp),
//                                contentAlignment = Alignment.Center
//                            ) {
//                                CircularProgressIndicator(color = Color.White)
//                            }
//                        }
//
//                        is WeatherUiState.Success -> {
//                            val weather = state.weather
//                            val temp = weather.main?.temp?.let { "${it.toInt()}°" } ?: "N/A"
//                            val condition = weather.weather?.firstOrNull()?.mainCondition ?: "Clear"
//                            val humidity = weather.main?.humidity?.let { "$it%" } ?: "N/A"
//                            val windSpeed = weather.wind?.speed?.let { "$it m/s" } ?: "N/A"
//                            val pressure = weather.main?.pressure?.let { "$it hPa" } ?: "N/A"
//
//                            // Header Display
//                            WeatherHeaderComponent(
//                                temperature = temp,
//                                condition = condition
//                            )
//
//                            Spacer(modifier = Modifier.height(24.dp))
//
//                            // Detail Cards Grid
//                            Row(
//                                modifier = Modifier.fillMaxWidth(),
//                                horizontalArrangement = Arrangement.spacedBy(12.dp)
//                            ) {
//                                WeatherDetailCard(
//                                    label = "Humidity",
//                                    value = humidity,
//                                    modifier = Modifier.weight(1f)
//                                )
//                                WeatherDetailCard(
//                                    label = "Wind Speed",
//                                    value = windSpeed,
//                                    modifier = Modifier.weight(1f)
//                                )
//                            }
//
//                            Spacer(modifier = Modifier.height(12.dp))
//
//                            Row(
//                                modifier = Modifier.fillMaxWidth(),
//                                horizontalArrangement = Arrangement.spacedBy(12.dp)
//                            ) {
//                                WeatherDetailCard(
//                                    label = "Air Pressure",
//                                    value = pressure,
//                                    modifier = Modifier.weight(1f)
//                                )
//                                WeatherDetailCard(
//                                    label = "Feels Like",
//                                    value = weather.main?.feelsLike?.let { "${it.toInt()}°" } ?: "N/A",
//                                    modifier = Modifier.weight(1f)
//                                )
//                            }
//
//                            Spacer(modifier = Modifier.height(12.dp))
//
//                            // ── Dynamic Hourly Forecast Card with AM/PM Formatting ──
//                            val hourlyItems = state.forecastResponse.take(8).mapIndexed { index, item ->
//                                val timeStr = formatHourlyTime(item.dtTxt, index)
//                                val tempStr = item.main?.temp?.let { "${it.toInt()}°" } ?: "N/A"
//                                val iconCode = item.weather?.firstOrNull()?.icon ?: "01d"
//                                HourlyItem(time = timeStr, iconCode = iconCode, temperature = tempStr)
//                            }
//
//                            HourlyForecastCard(hourlyList = hourlyItems)
//                        }
//
//                        is WeatherUiState.Error -> {
//                            Box(
//                                modifier = Modifier
//                                    .fillMaxWidth()
//                                    .height(200.dp),
//                                contentAlignment = Alignment.Center
//                            ) {
//                                Text(
//                                    text = "⚠️ ${state.message}",
//                                    style = MaterialTheme.typography.bodyLarge,
//                                    color = Color.Yellow
//                                )
//                            }
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
//
//// Helper function placed OUTSIDE WeatherScreen composable
//private fun formatHourlyTime(dtTxt: String?, index: Int): String {
//    if (index == 0) return "Now"
//    val timePart = dtTxt?.substringAfter(" ")?.take(5) ?: return ""
//    val parts = timePart.split(":")
//    if (parts.size != 2) return timePart
//    val hour24 = parts[0].toIntOrNull() ?: return timePart
//    val minute = parts[1]
//
//    val (hour12, amPm) = when {
//        hour24 == 0 -> Pair(12, "am")
//        hour24 == 12 -> Pair(12, "pm")
//        hour24 > 12 -> Pair(hour24 - 12, "pm")
//        else -> Pair(hour24, "am")
//    }
//    return "$hour12:$minute $amPm"
//}
//
