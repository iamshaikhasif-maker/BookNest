package com.example.booknest.core.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.booknest.R
import com.example.booknest.ui.theme.BlackColor
import com.example.booknest.ui.theme.DarkGreenColor
import com.example.booknest.ui.theme.GreyColor
import com.example.booknest.ui.theme.OrangeColor
import com.example.booknest.ui.theme.TextColor
import com.example.booknest.ui.theme.WhiteColor

@Composable
fun _PrimaryButton(
    modifier: Modifier = Modifier,
    label: String,
    icon: Int? = null,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            contentColor = Color.White,
            containerColor = OrangeColor
        ),
        contentPadding = PaddingValues(0.dp),
        modifier = modifier
            .height(55.dp)
            .fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = modifier
                .fillMaxWidth()
        ) {
            Text(
                label,
                color = WhiteColor,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                fontStyle = FontStyle.Italic
            )
            SpaceWidthComponent(10)
            if (icon != null)
                Image(
                    painter = painterResource(icon),
                    contentDescription = "icon",
                    modifier = modifier
                        .height(16.dp)
                        .width(16.dp),
                    contentScale = ContentScale.Fit
                )
        }
    }

}


@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    label: String,
    icon: Int? = null,
    enabled: Boolean = true,
    onClick: () -> Unit,
) {
    Box(
        modifier = modifier
    ) {
        _PrimaryButton(
            label = label,
            icon = icon,
            enabled = enabled,
        ) {
            onClick()
        }
    }

}

@Preview(showBackground = true)
@Composable
fun PrimaryButtonPreview() {
    PrimaryButton(
        label = "Begin Journey",
        icon = R.drawable.next_arrow,
        modifier = Modifier, onClick = {})
}