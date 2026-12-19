package com.example.weatherflow.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "weather_preferences")

class WeatherPreferences(private val context: Context) {
    companion object {
        private val LAST_CITY_KEY = stringPreferencesKey("last_city")
        private val SAVED_CITIES_KEY = stringSetPreferencesKey("saved_cities")
    }

    // Read the last searched city (safely with try-catch fallback)
    val lastCityFlow: Flow<String> = context.dataStore.data.map { preferences ->
        try {
            preferences[LAST_CITY_KEY] ?: "New Delhi"
        } catch (e: Exception) {
            "New Delhi"
        }
    }

    // Save a new city
    suspend fun saveLastCity(cityName: String) {
        try {
            context.dataStore.edit { preferences ->
                preferences[LAST_CITY_KEY] = cityName
                val currentCities = try {
                    preferences[SAVED_CITIES_KEY] ?: setOf("New Delhi", "Kasba")
                } catch (e: Exception) {
                    setOf("New Delhi", "Kasba")
                }
                preferences[SAVED_CITIES_KEY] = currentCities + cityName
            }
        } catch (e: Exception) {
            // Handle edit exception if any
        }
    }

    // Saved Cities List Flow (safely with try-catch fallback)
    val savedCitiesFlow: Flow<Set<String>> = context.dataStore.data.map { preferences ->
        try {
            preferences[SAVED_CITIES_KEY] ?: setOf("New Delhi", "Kasba")
        } catch (e: Exception) {
            setOf("New Delhi", "Kasba")
        }
    }

    // Remove a city from saved list
    suspend fun removedCity(cityName: String) {
        try {
            context.dataStore.edit { preferences ->
                val currentCities = try {
                    preferences[SAVED_CITIES_KEY] ?: setOf("New Delhi", "Kasba")
                } catch (e: Exception) {
                    setOf("New Delhi", "Kasba")
                }
                preferences[SAVED_CITIES_KEY] = currentCities - cityName
            }
        } catch (e: Exception) {
            // Handle edit exception if any
        }
    }
}
