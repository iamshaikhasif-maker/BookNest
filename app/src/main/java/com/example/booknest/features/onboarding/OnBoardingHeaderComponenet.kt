package com.example.booknest.features.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.booknest.R
import com.example.booknest.core.components.SpaceHeightComponent
import com.example.booknest.core.components.SpaceWidthComponent
import com.example.booknest.ui.theme.OrangeColor
import com.example.booknest.ui.theme.TextColor

@Composable
fun OnBoardingHeaderComponent(
    modifier: Modifier = Modifier,
    onSkipClick: () -> Unit = {},
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .height(70.dp).padding(horizontal = 28.dp),

        ) {
        Image(
            painter = painterResource(R.drawable.app_logo),
            contentDescription = "BG",
            modifier = modifier
                .height(50.dp)
                .width(50.dp),
            contentScale = ContentScale.FillBounds
        )
        SpaceWidthComponent(10)
        Column {
            Text(
                "BookNest",
                color = TextColor,
                fontSize = 18.sp,
                fontWeight = FontWeight.Normal,
                fontStyle = FontStyle.Italic
            )
            Text(
                "LITERARY\nEDITION",
                color = TextColor.copy(alpha = .5f),
                fontSize = 12.sp,
                fontWeight = FontWeight.Normal,

                )
        }
        Spacer(modifier = modifier.weight(1f))
        TextButton(
            onClick = {
                onSkipClick()
            },
        ) {
            Text(
                "Skip intro",
                color = TextColor.copy(alpha = .5f),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                fontStyle = FontStyle.Italic
            )
        }
    }
}



@Composable
fun OnBoardingHeadingTextComponent() {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    )
    {
        HorizontalDivider(
            color = OrangeColor.copy(alpha = .1f),
            modifier = Modifier.width(40.dp)
        )
        SpaceWidthComponent(5)
        Text(
            "BOOKNEST",
            color = TextColor.copy(alpha = .5f),
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            letterSpacing = 3.sp
        )
        SpaceWidthComponent(5)
        Box(
            modifier = Modifier
                .size(4.dp)
                .clip(shape = CircleShape)
                .background(color = TextColor)
        )
        SpaceWidthComponent(5)
        Text(
            "CHAPTER 01",
            color = TextColor.copy(alpha = .5f),
            fontSize = 12.sp,
            fontWeight = FontWeight.Normal,
            letterSpacing = 3.sp
        )
        HorizontalDivider(
            color = OrangeColor.copy(alpha = .1f),
            modifier = Modifier.width(40.dp)
        )
    }
}