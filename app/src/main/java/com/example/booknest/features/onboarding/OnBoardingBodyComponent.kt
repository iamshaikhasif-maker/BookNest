package com.example.booknest.features.onboarding

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.booknest.core.components.SpaceHeightComponent

@Composable
fun OnBoardingBodyComponent(
    modifier: Modifier = Modifier,
    onBoardingCompleted: () -> Unit,
) {
    OnBoardingHeadingTextComponent()
    SpaceHeightComponent(25)
    OnBoardingImageComponent()
}