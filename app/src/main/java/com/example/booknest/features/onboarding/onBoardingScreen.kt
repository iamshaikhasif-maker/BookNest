package com.example.booknest.features.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.booknest.R
import com.example.booknest.core.components.SpaceHeightComponent
import com.example.booknest.core.components.SpaceWidthComponent
import com.example.booknest.ui.theme.BgColor
import com.example.booknest.ui.theme.BlackColor
import com.example.booknest.ui.theme.DarkGreenColor
import com.example.booknest.ui.theme.GreyColor
import com.example.booknest.ui.theme.OrangeColor
import com.example.booknest.ui.theme.TextColor
import com.example.booknest.ui.theme.WhiteColor


@Composable
fun onBoardingScreen(
    modifier: Modifier = Modifier,
    onBoardingCompleted: () -> Unit,
) {
    Scaffold(
        modifier = modifier
            .fillMaxSize()
            .background(color = BgColor),
        containerColor = BgColor
    ) { padding ->
        Column(
            modifier = modifier
                .padding(padding)
                .fillMaxSize()
                .background(color = BgColor)
        ) {
            OnBoardingHeaderComponent {
                onBoardingCompleted()
            }
            HorizontalDivider(
                color = OrangeColor.copy(alpha = .1f),
            )
            SpaceHeightComponent(5)
            OnBoardingBodyComponent {}
        }
    }
}