package com.example.weatherflow.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.weatherflow.data.navigation.Screen
import com.example.weatherflow.presentation.ui.AddCitySearchScreen
import com.example.weatherflow.presentation.ui.ManageCitiesScreen
import com.example.weatherflow.presentation.ui.WeatherScreen
import com.example.weatherflow.presentation.viewmodel.WeatherViewModel

@Composable
fun WeatherNavGraph(
    viewModel: WeatherViewModel,
    modifier: Modifier = Modifier
) {
    val backStack = remember { mutableStateListOf<Any>(Screen.Home) }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                is Screen.Home -> NavEntry(key) {
                    WeatherScreen(
                        viewModel = viewModel,
                        onOpenManageCities = { backStack.add(Screen.ManageCities) },
                        modifier = modifier
                    )
                }
                is Screen.ManageCities -> NavEntry(key) {
                    val savedCities by viewModel.savedCities.collectAsState()
                    val citiesWeatherMap by viewModel.citiesWeatherMap.collectAsState()

                    androidx.compose.runtime.LaunchedEffect(Unit) {
                        viewModel.fetchAllSavedCitiesWeather()
                    }

                    ManageCitiesScreen(
                        savedCities = savedCities,
                        citiesWeatherMap = citiesWeatherMap,
                        onBack = { backStack.removeLastOrNull() },
                        onAddCityClick = { backStack.add(Screen.AddCitySearch) },
                        onDeleteCity = { cityName ->
                            viewModel.removeCity(cityName)
                        },
                        modifier = modifier
                    )
                }
                is Screen.AddCitySearch -> NavEntry(key) {
                    AddCitySearchScreen(
                        onCitySelected = {
                            cityName ->
                            // When a city is clicked, fetch it and pop back to Manage Cities or Home
                            viewModel.fetchWeather(cityName)
                            backStack.removeLastOrNull()
                        } ,
                        onCancel = {backStack.removeLastOrNull()}
                    )
                }
                else -> error("Unknown route: $key")
            }
        }
    )
}
