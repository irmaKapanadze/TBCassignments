package com.example.homework3.ui.theme.general

import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.homework3.ui.theme.local_theme.LocalColors

@Composable
fun AppLoader(modifier: Modifier) {
    CircularProgressIndicator(
        color = LocalColors.current.onBackground,
        strokeWidth = 2.dp,
        modifier = modifier
    )
}
