package com.example.booknest.features.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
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
import com.example.booknest.ui.theme.DarkGreenColor
import com.example.booknest.ui.theme.GreyColor
import com.example.booknest.ui.theme.OrangeColor
import com.example.booknest.ui.theme.TextColor
import com.example.booknest.ui.theme.WhiteColor

@Composable
fun OnBoardingImageComponent(
    modifier: Modifier = Modifier
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(340.dp),
    )
    {

        val shape = RoundedCornerShape(
            topStart = 150.dp,
            topEnd = 150.dp,
            bottomStart = 60.dp,
            bottomEnd = 60.dp
        )

        Box(
            modifier = modifier
                .width(316.dp)
                .height(312.dp)
                .clip(shape = shape)
                .border(.5.dp, TextColor, shape = shape)
                .background(OrangeColor.copy(alpha = .1f))
                .align(Alignment.Center),
        )

        Column(
            modifier = modifier
                .align(Alignment.TopCenter)

        ) {
            SpaceHeightComponent(60)
            Box(
                modifier = modifier
                    .size(240.dp)
                    .clip(shape = CircleShape)
                    .border(.5.dp, GreyColor, shape = CircleShape)
                    .background(OrangeColor.copy(alpha = .05f)),
            )
        }

        Column(
            modifier = modifier
                .align(Alignment.BottomCenter),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.onboarding_img_one),
                contentDescription = "onboarding_img_one",
                modifier = modifier
                    .height(270.dp)
                    .width(270.dp),
                contentScale = ContentScale.FillBounds
            )
            Box(
                modifier = modifier
                    .width(260.dp)
                    .height(50.dp)
                    .clip(shape = RoundedCornerShape(4.dp))
                    .background(DarkGreenColor),
            ) {
                Row(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(horizontal = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = modifier
                            .size(30.dp)
                            .clip(shape = CircleShape)
                            .border(.5.dp, OrangeColor.copy(alpha = .5f), shape = CircleShape)
                            .background(OrangeColor.copy(alpha = .3f)),
                        contentAlignment = Alignment.Center
                    ){
                        Image(
                            painter = painterResource(R.drawable.qouets),
                            contentDescription = "qouets",
                            modifier = modifier
                                .height(10.dp)
                                .width(10.dp),
                            contentScale = ContentScale.FillBounds
                        )
                    }
                    SpaceWidthComponent(10)
                    Text(
                        "“A reader lives a thousand lives before he dies.”",
                        color = WhiteColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Normal,
                        fontStyle = FontStyle.Italic                            )
                }
            }
        }
    }

}