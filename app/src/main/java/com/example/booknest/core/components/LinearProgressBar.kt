package com.example.booknest.core.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import com.example.booknest.R
import com.example.booknest.ui.theme.OrangeColor


@Composable
fun LinearProgressBar(
    modifier: Modifier = Modifier,
    progress: Float,
    width: Int = 120,
) {
    Box(
        modifier = modifier
            .width(width.dp)
            .height(4.dp)
            .clip(RoundedCornerShape(50))
            .background(
                color = OrangeColor.copy(alpha = 0.1f)
            )
    ) {
        Box(
            modifier = modifier
                .fillMaxWidth(progress)
                .fillMaxHeight()
                .clip(
                    shape = RoundedCornerShape((width/2).dp)
                )
                .background(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            OrangeColor,
                            OrangeColor.copy(alpha = 0.4f)
                        ),
                    )
                )
        )
    }
}