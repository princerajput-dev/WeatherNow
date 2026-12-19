package com.example.weatherflow.presentation.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AddCitySearchScreen(
    onCitySelected: (String) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }

    val topCities = listOf("New Delhi", "Kolkata", "Mumbai", "Chennai", "Lucknow")
    val worldCities = listOf("New York", "Paris", "London", "Tokyo", "Rome", "Dubai", "Moscow", "Sydney", "Singapore", "Beijing", "Athens")

    Surface(
        modifier = modifier.fillMaxSize(),
        color = Color(0xFF0B132B)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(16.dp)
        ) {
            // ── Top Search Bar & Cancel Button ──
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp),
                    placeholder = { Text("Search", fontSize = 14.sp, color = Color.White.copy(alpha = 0.5f)) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Search",
                            tint = Color.White.copy(alpha = 0.7f),
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    shape = RoundedCornerShape(24.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        focusedContainerColor = Color.White.copy(alpha = 0.15f),
                        unfocusedContainerColor = Color.White.copy(alpha = 0.15f),
                        focusedBorderColor = Color.Transparent,
                        unfocusedBorderColor = Color.Transparent
                    ),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            if (searchQuery.isNotBlank()) {
                                onCitySelected(searchQuery.trim())
                            }
                        }
                    )
                )

                TextButton(onClick = onCancel) {
                    Text(
                        "Cancel",
                        color = Color(0xFF29B6F6),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── Current City Section ──
            Text("Current city", fontSize = 14.sp, color = Color.White.copy(alpha = 0.6f))
            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                modifier = Modifier.clickable { onCitySelected("Kasba") },
                shape = RoundedCornerShape(20.dp),
                color = Color(0xFF1E88E5)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(imageVector = Icons.Default.LocationOn, contentDescription = "Location", tint = Color.White)
                    Text("Kasba", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ── Top Cities Section ──
            Text("Top cities", fontSize = 14.sp, color = Color.White.copy(alpha = 0.6f))
            Spacer(modifier = Modifier.height(12.dp))
            CityChipGrid(cities = topCities, onCityClick = onCitySelected)

            Spacer(modifier = Modifier.height(24.dp))

            // ── Top Cities - World Section ──
            Text("Top cities - World", fontSize = 14.sp, color = Color.White.copy(alpha = 0.6f))
            Spacer(modifier = Modifier.height(12.dp))
            CityChipGrid(cities = worldCities, onCityClick = onCitySelected)
        }
    }
}

@Composable
fun CityChipGrid(
    cities: List<String>,
    onCityClick: (String) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        cities.chunked(3).forEach { rowCities ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                rowCities.forEach { city ->
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onCityClick(city) },
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.1f)
                    ) {
                        Box(
                            modifier = Modifier.padding(vertical = 12.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = city, color = Color.White, fontSize = 14.sp)
                        }
                    }
                }
                repeat(3 - rowCities.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}
