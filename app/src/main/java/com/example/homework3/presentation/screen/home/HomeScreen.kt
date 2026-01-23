package com.example.homework3.presentation.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.homework3.R
import com.example.homework3.ui.theme.Radius
import com.example.homework3.ui.theme.Spacer
import com.example.homework3.ui.theme.Weight
import com.example.homework3.presentation.screen.home.model.MessageUi
import com.example.homework3.presentation.util.CollectSideEffect
import com.example.homework3.presentation.util.formatDate
import com.example.homework3.ui.theme.TBCTheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.homework3.ui.theme.DarkBlue
import com.example.homework3.ui.theme.DarkBlueGray
import com.example.homework3.ui.theme.Red

@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    snackbarHostState: SnackbarHostState,
) {
    val state by viewModel.state.collectAsState()
    LaunchedEffect(Unit) {
        viewModel.onEvent(HomeEvent.OnScreenStart)
    }
    CollectSideEffect(viewModel.sideEffect) { effect ->
        when (effect) {
            is HomeSideEffect.ShowError -> {
                snackbarHostState.showSnackbar(
                    message = effect.message
                )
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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBlueGray)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Spacer.spacing24, vertical = Spacer.spacing16),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                modifier = Modifier
                    .weight(1f)
                    .height(Spacer.spacing48),
                shape = Radius.radius12,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.secondaryContainer
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = Spacer.spacing24),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.path_2),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSecondary
                    )

                    Spacer(modifier = Modifier.width(Spacer.spacing16))

                    Text(
                        text = "Search",
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.width(Spacer.spacing16))
            Box(
                modifier = Modifier
                    .size(Spacer.spacing48)
                    .clip(Radius.radius12)
                    .background(Color(0xFF4BE3A2)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.group_33077),
                    contentDescription = null,
                    tint = Color.Unspecified
                )
            }
        }
        Spacer(modifier = Modifier.height(Spacer.spacing24))
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = Spacer.spacing24),
            verticalArrangement = Arrangement.spacedBy(Spacer.spacing16)
        ) {
            items(state.messages) { message ->
                MessageItem(message)
            }
        }
    }
}

@Composable
fun MessageItem(item: MessageUi){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
            AsyncImage(
                model = item.image,
                contentDescription = null,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape),
                contentScale = ContentScale.Crop
            )

        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(
                text = item.owner,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = item.lastMessage,
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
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