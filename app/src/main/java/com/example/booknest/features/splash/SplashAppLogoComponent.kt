package com.example.booknest.features.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.booknest.R
import com.example.booknest.ui.theme.OrangeColor

@Composable
fun SplashAppLogoComponent(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(
                height = 134.dp, width = 110.dp
            )
            .shadow(
                elevation = 10.dp, shape = RoundedCornerShape(
                    topStart = 80.dp, topEnd = 80.dp, bottomStart = 10.dp, bottomEnd = 10.dp
                ),
                spotColor = OrangeColor
            )
            .background(
                color = Color.White, shape = RoundedCornerShape(
                    topStart = 80.dp, topEnd = 80.dp, bottomStart = 10.dp, bottomEnd = 10.dp
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.app_logo),
            contentDescription = "BG",
            modifier = modifier.size(
                height = 64.dp, width = 64.dp
            ),
            contentScale = ContentScale.Fit
        )
    }
}