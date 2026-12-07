package com.example.booknest.core.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SpaceHeightComponent(space: Int) {
    Spacer(modifier = Modifier.height(space.dp))
}

@Composable
fun SpaceWidthComponent(space: Int) {
    Spacer(modifier = Modifier.width(space.dp))
}