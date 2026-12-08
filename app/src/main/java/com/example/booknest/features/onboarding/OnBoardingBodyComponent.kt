package com.example.booknest.features.onboarding

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.booknest.R
import com.example.booknest.core.components.PrimaryButton
import com.example.booknest.core.components.SpaceHeightComponent
import com.example.booknest.ui.theme.GreyColor
import com.example.booknest.ui.theme.OrangeColor
import com.example.booknest.ui.theme.TextColor
import com.example.booknest.ui.theme.WhiteColor

@Composable
fun OnBoardingBodyComponent(
    modifier: Modifier = Modifier,
    onBoardingCompleted: () -> Unit,
) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OnBoardingHeadingTextComponent()
            SpaceHeightComponent(25)
            OnBoardingImageComponent()
            SpaceHeightComponent(25)
            Text(
                "Discover Your",
                color = TextColor,
                fontSize = 32.sp,
                fontWeight = FontWeight.Medium,
                fontStyle = FontStyle.Normal
            )
            SpaceHeightComponent(5)
            Text(
                "Next Great Read",
                color = OrangeColor,
                fontSize = 32.sp,
                fontWeight = FontWeight.Normal,
                fontStyle = FontStyle.Italic
            )
            SpaceHeightComponent(10)
            Text(
                "Immerse yourself in thousands of curated\nmasterworks, bespoke literary journeys, and\nrecommendations tailored to your taste.",
                color = GreyColor,
                fontSize = 12.sp,
                fontWeight = FontWeight.Light,
                fontStyle = FontStyle.Normal,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.weight(1f))
            PrimaryButton(
                label = "Begin Journey",
                icon = R.drawable.next_arrow,
                modifier = Modifier.padding(horizontal = 60.dp)
            ) {
                onBoardingCompleted()
            }
            SpaceHeightComponent(10)
            OnBoardingRichText()
        }
    }

}


@Composable
fun OnBoardingRichText() {
    Text(
        text = buildAnnotatedString {
            withStyle(
                SpanStyle(
                    color = GreyColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Light,
                    fontStyle = FontStyle.Italic,
                )
            ) {
                append("Member of BookNest? ")
            }

            pushLink(
                LinkAnnotation.Clickable(
                    tag = "SIGN_IN",
                    linkInteractionListener = {
                        println("Sign In clicked")
                    }
                )
            )
            withStyle(
                SpanStyle(
                    color = GreyColor,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    fontStyle = FontStyle.Normal,
                    textDecoration = TextDecoration.Underline
                )
            ) {
                append("Sign In")
            }
            pop()
        }
    )
}