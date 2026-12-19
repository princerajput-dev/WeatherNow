package com.example.weatherflow.data.navigation

sealed interface Screen {
    object Home : Screen
    object ManageCities : Screen
    object AddCitySearch : Screen
}