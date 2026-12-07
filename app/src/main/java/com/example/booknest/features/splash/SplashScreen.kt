package com.example.booknest.features.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.booknest.R
import com.example.booknest.core.components.SpaceHeightComponent
import com.example.booknest.ui.theme.BgColor
import com.example.booknest.ui.theme.OrangeColor
import com.example.booknest.ui.theme.TextColor

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    vm: SplashVM = hiltViewModel(),
    onSplashCompleted: () -> Unit,
) {
    val loading by vm.loading.collectAsState()

    LaunchedEffect(Unit) {
        vm.loading.collect { progress ->
            if (progress >= 1f) {
                onSplashCompleted()
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(color = BgColor)
    ) {Image(
        painter = painterResource(R.drawable.bg),
        contentDescription = "BG",
        modifier = modifier.fillMaxSize(),
        contentScale = ContentScale.FillBounds
    )

        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier.fillMaxSize(),
        ) {
            SplashAppLogoComponent(modifier = modifier)
            SpaceHeightComponent(32)
            SplashTextComponent(modifier = modifier, progress = loading)
        }

        Column(
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier.fillMaxSize(),
        ) {
            Box(
                modifier = modifier
                    .height(2.dp)
                    .width(48.dp)
                    .background(
                        color = OrangeColor.copy(alpha = 0.05f),
                        shape = RoundedCornerShape(10.dp),
                    )
            )
            SpaceHeightComponent(12)
            Text(
                "BOOKNEST V2.4",
                color = TextColor.copy(alpha = .5f),
                fontSize = 11.sp,
                fontWeight = FontWeight.Thin,
                letterSpacing = 2.2.sp
            )
            SpaceHeightComponent(32)
        }
    }
}
