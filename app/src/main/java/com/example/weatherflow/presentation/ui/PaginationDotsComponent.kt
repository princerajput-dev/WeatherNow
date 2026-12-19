package com.example.weatherflow.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun PaginationDotsComponents(
    totalDots : Int = 4 ,
    selectedIndex : Int ,
    modifier: Modifier = Modifier
)
{
    Row(
        modifier = modifier ,
        horizontalArrangement = Arrangement.spacedBy(8.dp) ,
        verticalAlignment = Alignment.CenterVertically
    )
    {
       repeat(totalDots)
       {
           index ->
           val isSelected = index == selectedIndex
           val dotColor = if(isSelected) Color.White else Color.White.copy(alpha = 0.4f)
           val dotSize = if(isSelected) 8.dp else 6.dp
           Box(
               modifier = Modifier
                   .size(dotSize)
                   .clip(CircleShape)
                   .background(dotColor)
           )
       }

    }
}
