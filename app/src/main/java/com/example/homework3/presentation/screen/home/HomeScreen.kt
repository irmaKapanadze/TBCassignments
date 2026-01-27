package com.example.homework3.presentation.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.homework3.R
import com.example.homework3.presentation.screen.home.model.TourUi
import com.example.homework3.presentation.util.CollectSideEffect
import com.example.homework3.ui.theme.Spacer
import com.example.homework3.ui.theme.TBCTheme
import com.example.homework3.ui.theme.Weight

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    snackBarHostState: SnackbarHostState,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LaunchedEffect(Unit) {
        viewModel.onEvent(HomeEvent.LoadTours)
    }
    CollectSideEffect(viewModel.sideEffect) { effect ->
        when (effect) {
            is HomeSideEffect.ShowError -> {
                snackBarHostState.showSnackbar(
                    message = effect.error
                )
            }
        }
    }
    HomeContent(state)
}

@Composable
fun HomeContent(
    state: HomeState
) {
    Box(Modifier
        .fillMaxSize()
        .background(MaterialTheme.colorScheme.secondaryContainer)) {
        Column(
            Modifier
                .fillMaxSize()
                .padding(vertical = Spacer.spacing48)
        ) {
            Text(
                text = stringResource(R.string.statistics),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(
                    horizontal = Spacer.spacing24,
                    vertical = Spacer.spacing48
                )
            )
            val pagerState = rememberPagerState(
                initialPage = state.currentPage,
                pageCount = { state.tours.size }
            )
            HorizontalPager(
                state = pagerState,
                contentPadding = PaddingValues(horizontal = 32.dp),
                pageSpacing = Spacer.spacing16
            ) { page ->
                CardItem(
                    item = state.tours[page]
                )
            }
        }
        if (state.isLoading){
            CircularProgressIndicator(Modifier.align (Alignment.Center))
        }
    }
}

@Composable
fun CardItem(item: TourUi) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(Spacer.spacing500)
            .clip(RoundedCornerShape(Spacer.spacing24))
    ) {
        AsyncImage(
            modifier = Modifier.fillMaxSize(),
            model = item.photo,
            contentDescription = null,
            contentScale = ContentScale.Crop,
        )
        Column(Modifier.fillMaxSize().padding(Spacer.spacing16)) {
            Row {
                Icon(
                    painter = painterResource(
                        R.drawable.location_pin_svgrepo_com
                    ),
                    contentDescription = null,
                    tint = Color.Unspecified
                )
                Text(text=item.location, style = MaterialTheme.typography.headlineSmall,color= MaterialTheme.colorScheme.onPrimary)
                Spacer(Modifier.weight(Weight.weight1))
                Icon(
                    painter = painterResource(
                        R.drawable.fire_fill_svgrepo_com
                    ),
                    contentDescription = null,
                    tint = Color.Unspecified,)
                Text(text=item.number.toString(), style = MaterialTheme.typography.headlineSmall,color= MaterialTheme.colorScheme.onPrimary)
            }
            Spacer(Modifier.weight(Weight.weight1))
            Text(text=item.title, style = MaterialTheme.typography.headlineMedium,color= MaterialTheme.colorScheme.onPrimary)
            Spacer(Modifier.height(Spacer.spacing16))
            Row {
                Text(text=stringResource(R.string.price,item.price), style = MaterialTheme.typography.headlineSmall,color= MaterialTheme.colorScheme.onPrimary)
                Spacer(Modifier.weight(Weight.weight1))
                RatingBar(item.stars)
            }
        }
    }
}
@Composable
fun RatingBar(
    rating: Int,
    maxRating: Int = 5
) {
    Row{
        repeat(maxRating) { index ->
            val isFilled = index < rating

            Icon(
                imageVector = if (isFilled)
                    Icons.Filled.Star
                else
                    Icons.Outlined.Star,
                contentDescription = null,
                tint = if (isFilled)
                    MaterialTheme.colorScheme.background
                else
                    MaterialTheme.colorScheme.background.copy(alpha = 0.4f)
            )
        }
    }
}

@Composable
@Preview
fun HomeScreenPreview() {
    TBCTheme {
        HomeContent(HomeState())
    }
}