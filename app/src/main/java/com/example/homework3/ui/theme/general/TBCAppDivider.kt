package com.example.homework3.ui.theme.general

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.homework3.ui.theme.local_theme.LocalColors

@Composable
fun TBCAppDivider(
    modifier: Modifier = Modifier,
    thickness: Dp = 1.dp,
) {
    val colors = LocalColors.current

    Divider(
        modifier = modifier
            .fillMaxWidth()
            .height(thickness),
        color = colors.onBackground
    )
}
