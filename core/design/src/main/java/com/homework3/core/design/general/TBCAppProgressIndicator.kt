package com.homework3.core.design.general

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.homework3.core.design.local_theme.LocalColors

@Composable
fun AppLoader(modifier: Modifier) {
    CircularProgressIndicator(
        color = LocalColors.current.onBackground,
        strokeWidth = 2.dp,
        modifier = modifier
    )
}
