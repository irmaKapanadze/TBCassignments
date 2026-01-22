package com.example.homework3.presentation.screen.home

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.homework3.R
import com.example.homework3.Radius
import com.example.homework3.Spacer
import com.example.homework3.Weight
import com.example.homework3.presentation.util.CollectSideEffect
import com.example.homework3.ui.theme.TBCTheme

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    LaunchedEffect(Unit) {
        viewModel.onEvent(HomeEvent.OnScreenStart)
    }
    CollectSideEffect(viewModel.sideEffect) { effect ->
        when (effect) {
            is HomeSideEffect.ShowError -> {
                Toast.makeText(
                    context,
                    effect.message,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    HomeContent(
        state = state,
        onEvent = viewModel::onEvent
    )
}

@Composable
fun HomeContent(
    state: HomeState,
    onEvent: (HomeEvent) -> Unit,
) {
    Column(Modifier.padding(Spacer.spacing16)) {
        Row {
            Icon(
                painterResource(R.drawable.group_33077),
                contentDescription = null,
                tint = Color.Unspecified
            )
            Spacer(Modifier.weight(Weight.weight1))
            Text(
                text = stringResource(R.string.my_orders),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.weight(Weight.weight1))
            Icon(
                painterResource(R.drawable.bell_pin),
                contentDescription = null,
                tint = Color.Unspecified
            )
        }
        Spacer(Modifier.height(Spacer.spacing24))
        LazyRow {
            item( key = System.currentTimeMillis()) {

            }
        }
    }
}

@Composable
private fun StatusItem(
    text: String,
    isSelected: Boolean,
) {
    Box(
        Modifier
            .padding(Spacer.spacing16, Spacer.spacing8)
            .clip(Radius.radius30)
            .background(
                if (isSelected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                }
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = if (isSelected) {
                MaterialTheme.colorScheme.onPrimary
            } else {
                MaterialTheme.colorScheme.onBackground
            },
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Composable
@Preview
fun HomeScreenPreview() {
    TBCTheme {
        HomeContent(
            state = HomeState(),
            onEvent = { }
        )
    }
}