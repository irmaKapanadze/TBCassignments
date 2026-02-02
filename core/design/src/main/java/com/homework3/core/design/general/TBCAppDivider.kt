package com.homework3.core.design.general

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.homework3.core.design.local_theme.LocalColors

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
