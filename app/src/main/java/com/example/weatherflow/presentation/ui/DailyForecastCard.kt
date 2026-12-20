package com.example.weatherflow.presentation.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherflow.presentation.ui.components.WeatherIconComponent

data class DailyItem(
    val dayName: String,
    val date: String,
    val condition: String,
    val iconCode: String,
    val highTemp: Int,
    val lowTemp: Int
)

@Composable
fun DailyForecastCard(
    dailyList: List<DailyItem>,
    modifier: Modifier = Modifier
) {
    var isLineView by remember { mutableStateOf(true) }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Black.copy(alpha = 0.2f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Header Title & Line/List Toggle Pill
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Multi-day forecast",
                    fontSize = 14.sp,
                    color = Color.White.copy(alpha = 0.7f),
                    fontWeight = FontWeight.Medium
                )

                // Line / List Segmented Toggle Pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color.Black.copy(alpha = 0.2f))
                        .padding(4.dp),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    // Line Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (isLineView) Color.White.copy(alpha = 0.3f) else Color.Transparent)
                            .clickable { isLineView = true }
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Line", fontSize = 12.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }

                    // List Button
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (!isLineView) Color.White.copy(alpha = 0.3f) else Color.Transparent)
                            .clickable { isLineView = false }
                            .padding(horizontal = 12.dp, vertical = 4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("List", fontSize = 12.sp, color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (isLineView) {
                // ── LINE GRAPH VIEW ──
                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    dailyList.forEach { item ->
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = item.dayName,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = item.date,
                                fontSize = 11.sp,
                                color = Color.White.copy(alpha = 0.6f)
                            )

                            WeatherIconComponent(
                                iconCode = item.iconCode,
                                modifier = Modifier.size(24.dp)
                            )

                            Text(
                                text = "${item.highTemp}°",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                val highTemps = dailyList.map { it.highTemp.toFloat() }
                val lowTemps = dailyList.map { it.lowTemp.toFloat() }

                TemperatureLineGraph(
                    highTemps = highTemps,
                    lowTemps = lowTemps,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(70.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    dailyList.forEach { item ->
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${item.lowTemp}°",
                                fontSize = 13.sp,
                                color = Color.White.copy(alpha = 0.7f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                // ── LIST VIEW (3-Column Alignment) ──
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    dailyList.forEach { item ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Column 1: Date + Day Name (Left aligned)
                            Column(
                                modifier = Modifier.weight(1.5f)
                            ) {
                                Text(
                                    text = item.dayName,
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                                Text(
                                    text = item.date,
                                    fontSize = 12.sp,
                                    color = Color.White.copy(alpha = 0.6f)
                                )
                            }

                            // Column 2: Weather Icon + Condition (Center aligned)
                            Row(
                                modifier = Modifier.weight(2f),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Start
                            ) {
                                WeatherIconComponent(
                                    iconCode = item.iconCode,
                                    modifier = Modifier.size(24.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = item.condition,
                                    fontSize = 13.sp,
                                    color = Color.White.copy(alpha = 0.8f),
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            // Column 3: Low / High Temp Range (Right aligned)
                            Row(
                                modifier = Modifier.weight(1.2f),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "${item.lowTemp}°",
                                    fontSize = 15.sp,
                                    color = Color.White.copy(alpha = 0.7f)
                                )
                                Text(
                                    text = " / ",
                                    fontSize = 15.sp,
                                    color = Color.White.copy(alpha = 0.4f)
                                )
                                Text(
                                    text = "${item.highTemp}°",
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TemperatureLineGraph(
    highTemps: List<Float>,
    lowTemps: List<Float>,
    modifier: Modifier = Modifier
) {
    val allTemps = highTemps + lowTemps
    val minTemp = (allTemps.minOrNull() ?: 0f) - 2f
    val maxTemp = (allTemps.maxOrNull() ?: 10f) + 2f
    val tempRange = (maxTemp - minTemp).coerceAtLeast(1f)

    Canvas(modifier = modifier) {
        val count = highTemps.size
        if (count == 0) return@Canvas
        val colWidth = size.width / count

        // Calculate points aligned to column centers
        val highPoints = highTemps.mapIndexed { index, temp ->
            val x = (index + 0.5f) * colWidth
            val y = size.height * (1f - (temp - minTemp) / tempRange)
            Offset(x, y)
        }

        val lowPoints = lowTemps.mapIndexed { index, temp ->
            val x = (index + 0.5f) * colWidth
            val y = size.height * (1f - (temp - minTemp) / tempRange)
            Offset(x, y)
        }

        // Draw High Temp Curve & Dots
        val highPath = Path().apply {
            if (highPoints.isNotEmpty()) {
                moveTo(highPoints[0].x, highPoints[0].y)
                for (i in 0 until highPoints.size - 1) {
                    val p1 = highPoints[i]
                    val p2 = highPoints[i + 1]
                    val controlPoint1 = Offset((p1.x + p2.x) / 2f, p1.y)
                    val controlPoint2 = Offset((p1.x + p2.x) / 2f, p2.y)
                    cubicTo(controlPoint1.x, controlPoint1.y, controlPoint2.x, controlPoint2.y, p2.x, p2.y)
                }
            }
        }

        drawPath(
            path = highPath,
            color = Color.White,
            style = Stroke(width = 2.5.dp.toPx())
        )

        highPoints.forEach { point ->
            drawCircle(color = Color.White, radius = 4.dp.toPx(), center = point)
        }

        // Draw Low Temp Curve & Dots
        val lowPath = Path().apply {
            if (lowPoints.isNotEmpty()) {
                moveTo(lowPoints[0].x, lowPoints[0].y)
                for (i in 0 until lowPoints.size - 1) {
                    val p1 = lowPoints[i]
                    val p2 = lowPoints[i + 1]
                    val controlPoint1 = Offset((p1.x + p2.x) / 2f, p1.y)
                    val controlPoint2 = Offset((p1.x + p2.x) / 2f, p2.y)
                    cubicTo(controlPoint1.x, controlPoint1.y, controlPoint2.x, controlPoint2.y, p2.x, p2.y)
                }
            }
        }

        drawPath(
            path = lowPath,
            color = Color.White.copy(alpha = 0.6f),
            style = Stroke(width = 2.5.dp.toPx())
        )

        lowPoints.forEach { point ->
            drawCircle(color = Color.White.copy(alpha = 0.8f), radius = 3.5.dp.toPx(), center = point)
        }
    }
}

