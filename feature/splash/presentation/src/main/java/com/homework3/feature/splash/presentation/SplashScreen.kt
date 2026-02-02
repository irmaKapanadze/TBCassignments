package com.homework3.feature.splash.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.homework3.core.design.local_theme.LocalColors
import com.homework3.core.presentation.CollectSideEffect
import com.homework3.core.res.R
@Composable
fun SplashScreen(
    viewModel: SplashViewModel = hiltViewModel(),
    onNavigateHome: () -> Unit
) {
    LaunchedEffect(Unit) {
        viewModel.onEvent(SplashEvent.OnStartSplash)
    }
    DisposableEffect(Unit) {
        onDispose {
            viewModel.onEvent(SplashEvent.OnStopSplash)
        }
    }
    viewModel.sideEffect.CollectSideEffect { effect ->
        when (effect) {
            SplashSideEffect.NavigateToHome -> onNavigateHome()
        }
    }
    SplashContent()
}

@Composable
fun SplashContent() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = LocalColors.current.background),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(
                id = R.drawable.ic_launcher_foreground
            ),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(128.dp)
                .clip(CircleShape)
        )
    }
}



@Preview
@Composable
fun SplashScreenPreview(){
    SplashScreen(onNavigateHome = {})
}