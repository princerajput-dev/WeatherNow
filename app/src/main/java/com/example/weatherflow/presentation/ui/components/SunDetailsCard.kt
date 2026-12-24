package com.example.weatherflow.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Sunrise & Sunset Card component displaying:
 * - Sunset & Sunrise header icons + labels
 * - Sun timeline progress track with position indicator icon (increased size)
 * - Sunset & Sunrise formatted times
 */
@Composable
fun SunDetailsCard(
    modifier: Modifier = Modifier,
    sunriseTime: String = "7:22 am",
    sunsetTime: String = "5:24 pm",
    progress: Float = 0.65f,
    isNight: Boolean = false,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Black.copy(alpha = 0.25f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Top Row: Sunset (Left) & Sunrise (Right) Icons + Labels
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Sunset (Left)
                Column(horizontalAlignment = Alignment.Start) {
                    Icon(
                        imageVector = Icons.Outlined.WbSunny,
                        contentDescription = "Sunset",
                        tint = Color.White.copy(alpha = 0.8f),
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Sunset",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }

                // Sunrise (Right)
                Column(horizontalAlignment = Alignment.End) {
                    Icon(
                        imageVector = Icons.Default.WbSunny,
                        contentDescription = "Sunrise",
                        tint = Color.White.copy(alpha = 0.8f),
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "Sunrise",
                        fontSize = 13.sp,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Timeline Track Bar with Sun/Moon Position Indicator Icon (Increased size)
            SunTimelineBar(progress = progress, isNight = isNight)

            Spacer(modifier = Modifier.height(14.dp))

            // Bottom Row: Sunset Time (Left) & Sunrise Time (Right)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = sunsetTime,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = sunriseTime,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
private fun SunTimelineBar(
    progress: Float,
    isNight: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(32.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        // Track line (Increased height to 6.dp)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(Color.White.copy(alpha = 0.25f))
        )

        // Sun / Moon Indicator Icon along track (Increased size to 28.dp)
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val iconSize = 28.dp
            val maxOffset = (maxWidth - iconSize).coerceAtLeast(0.dp)
            val indicatorOffset = maxOffset * progress.coerceIn(0f, 1f)

            Icon(
                imageVector = if (isNight) Icons.Default.NightsStay else Icons.Default.WbSunny,
                contentDescription = "Position Indicator",
                tint = Color.White,
                modifier = Modifier
                    .offset(x = indicatorOffset)
                    .size(iconSize)
                    .background(Color(0xFF161C3B), CircleShape)
                    .padding(3.dp)
            )
        }
    }
}
