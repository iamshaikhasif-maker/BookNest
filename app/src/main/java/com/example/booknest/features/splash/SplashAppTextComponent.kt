package com.example.booknest.features.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.booknest.R
import com.example.booknest.core.components.LinearProgressBar
import com.example.booknest.core.components.SpaceHeightComponent
import com.example.booknest.core.components.SpaceWidthComponent
import com.example.booknest.ui.theme.OrangeColor
import com.example.booknest.ui.theme.TextColor

@Composable
fun SplashTextComponent(
    modifier: Modifier = Modifier,
    progress: Float = 0.7f,
){
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier,
    ) {
        Box(
            modifier = modifier
                .background(
                    color = OrangeColor.copy(alpha = 0.1f),
                    shape = RoundedCornerShape(10.dp),
                )
                .padding(horizontal = 10.dp)
        ) {
            Text(
                "THE PRIVATE PRESS",
                color = OrangeColor,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.2.sp
            )
        }
        SpaceHeightComponent(8)
        Text(
            "BookNest",
            color = TextColor,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
        )
        SpaceHeightComponent(8)
        Text(
            "“Where timeless prose finds a sanctuary.”",
            color = TextColor.copy(alpha = .5f),
            fontSize = 16.sp,
            fontWeight = FontWeight.Thin,
            fontStyle = FontStyle.Italic
        )
        SpaceHeightComponent(40)
        LinearProgressBar(
            progress = progress
        )
        SpaceHeightComponent(14)
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Text(
                "Welcome, reader.",
                color = TextColor.copy(alpha = .5f),
                fontSize = 11.sp,
                fontWeight = FontWeight.Thin,
            )
            SpaceWidthComponent(3)
            Image(
                painter = painterResource(R.drawable.pen),
                contentDescription = "pen",
                modifier = modifier.size(12.dp),
                contentScale = ContentScale.Fit
            )
        }
    }
}