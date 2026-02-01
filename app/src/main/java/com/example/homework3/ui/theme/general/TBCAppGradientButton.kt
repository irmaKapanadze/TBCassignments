package com.example.homework3.ui.theme.general

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.homework3.ui.theme.local_theme.LocalColors
import com.example.homework3.ui.theme.local_theme.LocalTypography

@Composable
fun TBCAppGradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = LocalColors.current
    val fonts = LocalTypography.current

    Box(
        modifier = modifier
            .height(52.dp)
            .shadow(
                elevation = 10.dp,
                shape = Radius.radius32,
                clip = false
            )
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF5B7CFA),
                        Color(0xFF4FD1A1)
                    )
                ),
                shape = Radius.radius32
            )
            .clickable { onClick() }
            .padding(horizontal = 28.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = text,
                style = fonts.bodyLarge,
                color = Color.White
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "→",
                style = fonts.bodyLarge,
                color = Color.White
            )
        }
    }
}