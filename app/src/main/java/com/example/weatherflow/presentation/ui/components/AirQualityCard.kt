package com.example.weatherflow.presentation.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Data model for Air Quality information displayed in the top card.
 */
data class AirQualityInfo(
    val aqi: Int = 116,
    val status: String = "Unhealthy for Sensitive ...",
    val primaryAdvice: String = "Anyone could experience some irritation.",
    val secondaryAdvice: String = "Children and people with respiratory disease ...",
    val maxAqi: Int = 300,
) {
    val progress: Float
        get() = (aqi.toFloat() / maxAqi.toFloat()).coerceIn(0f, 1f)
}

/**
 * Air Quality Card Component matching modern weather app designs with
 * glassmorphic translucent card, divider, status, advisories, and gradient AQI bar.
 */
@Composable
fun AirQualityCard(
    modifier: Modifier = Modifier,
    airQualityInfo: AirQualityInfo = AirQualityInfo(),
    onCardClick: () -> Unit = {},
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onCardClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Black.copy(alpha = 0.25f)
        )
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
        ) {
            // Header Row: "Air quality" + Chevron Icon
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Air quality",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.7f)
                )
                Icon(
                    imageVector = Icons.Default.ChevronRight,
                    contentDescription = "Air Quality Details",
                    tint = Color.White.copy(alpha = 0.7f),
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Thin Horizontal Divider
            HorizontalDivider(
                color = Color.White.copy(alpha = 0.12f),
                thickness = 1.dp
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Main Status Text & AQI Value Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = airQualityInfo.status,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                Text(
                    text = airQualityInfo.aqi.toString(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Line 1: Primary Health Advisory
            Text(
                text = airQualityInfo.primaryAdvice,
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.85f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(2.dp))

            // Line 2: Vulnerable Group Advisory
            Text(
                text = airQualityInfo.secondaryAdvice,
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.65f),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            // AQI Multi-Color Linear Gradient Bar with position indicator dot
            AqiSpectrumBar(progress = airQualityInfo.progress)
        }
    }
}

@Composable
private fun AqiSpectrumBar(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    val gradientColors = listOf(
        Color(0xFF00E400), // Green (Good: 0-50)
        Color(0xFFFFEB3B), // Yellow (Moderate: 51-100)
        Color(0xFFFF7E00), // Orange (Unhealthy for Sensitive: 101-150)
        Color(0xFFFF0000), // Red (Unhealthy: 151-200)
        Color(0xFF99004C), // Purple (Very Unhealthy: 201-300)
        Color(0xFF7E0023)  // Maroon (Hazardous: 301+)
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(10.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        // Gradient Track
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(Brush.horizontalGradient(gradientColors))
        )

        // White Indicator Dot
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val dotSize = 10.dp
            val maxOffset = (maxWidth - dotSize).coerceAtLeast(0.dp)
            val indicatorOffset = maxOffset * progress

            Box(
                modifier = Modifier
                    .offset(x = indicatorOffset)
                    .size(dotSize)
                    .clip(CircleShape)
                    .background(Color.White)
            )
        }
    }
}
