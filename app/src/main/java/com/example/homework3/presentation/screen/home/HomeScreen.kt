package com.example.homework3.presentation.screen.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import com.example.homework3.presentation.screen.home.model.OrderUi
import com.example.homework3.presentation.util.CollectSideEffect
import com.example.homework3.presentation.util.formatDate
import com.example.homework3.ui.theme.TBCTheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox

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

@OptIn(ExperimentalMaterial3Api::class)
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
        LazyRow(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacer.spacing24)
        ) {
            items(items = state.statuses, key = { it }) { status ->
                StatusItem(
                    text = status,
                    isSelected = status == state.selectedStatus,
                    onClick = {
                        onEvent(HomeEvent.OnStatusSelected(status))
                    }
                )
            }
        }
        Spacer(Modifier.height(Spacer.spacing24))
        PullToRefreshBox(
            isRefreshing = state.isLoading,
            onRefresh = { onEvent(HomeEvent.Refresh) },
            modifier = Modifier.fillMaxWidth()
        ) {
            LazyColumn(
                Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(Spacer.spacing16)
            ) {
                items(
                    items = state.orders,
                    key = { it.trackingNumber }
                ) { order ->
                    OrderItem(order) {
                        onEvent(HomeEvent.OnDetailsClick(order.trackingNumber))
                    }
                }
            }
        }

    }
    if (state.showBottomSheet) {

        ModalBottomSheet(
            onDismissRequest = {
                onEvent(HomeEvent.CloseBottomSheet)
            }
        ) {

            BottomSheetContent(
                state = state,
                onEvent = onEvent
            )
        }
    }
}

@Composable
fun BottomSheetContent(
    state: HomeState,
    onEvent: (HomeEvent) -> Unit,
) {

    Column(
        Modifier
            .fillMaxWidth()
            .padding(Spacer.spacing24),
        verticalArrangement = Arrangement.spacedBy(Spacer.spacing16)
    ) {

        Text(
            text = stringResource(R.string.change_status),
            style = MaterialTheme.typography.headlineSmall
        )

        StatusOption(
            text = stringResource(R.string.delivered),
            isSelected = state.tempSelectedStatus == stringResource(R.string.delivered)
        ) {
            onEvent(HomeEvent.OnTempStatusSelected("Delivered"))
        }

        StatusOption(
            text = stringResource(R.string.canceled),
            isSelected = state.tempSelectedStatus == stringResource(R.string.canceled)
        ) {
            onEvent(HomeEvent.OnTempStatusSelected("Canceled"))
        }

        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            enabled = state.tempSelectedStatus.isNotEmpty(),
            onClick = {
                onEvent(
                    HomeEvent.OnStatusChange(
                        orderId = state.selectedOrder,
                        newStatus = state.tempSelectedStatus
                    )
                )
            }
        ) {
            Text(stringResource(R.string.confirm))
        }
    }
}

@Composable
fun StatusOption(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(Radius.radius12)
            .background(
                if (isSelected)
                    MaterialTheme.colorScheme.primary
                else
                    MaterialTheme.colorScheme.surfaceVariant
            )
            .clickable { onClick() }
            .padding(Spacer.spacing16)
    ) {
        Text(
            text = text,
            color = if (isSelected)
                MaterialTheme.colorScheme.onPrimary
            else
                MaterialTheme.colorScheme.onBackground
        )
    }
}


@Composable
private fun StatusItem(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    Box(
        Modifier
            .clip(Radius.radius30)
            .background(
                if (isSelected) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.surfaceVariant
                }
            )
            .clickable { onClick() }
            .padding(Spacer.spacing16, Spacer.spacing8),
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
private fun OrderItem(item: OrderUi, onDetailsClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    ) {
        Column(
            Modifier
                .wrapContentSize()
                .clip(Radius.radius12)
                .padding(Spacer.spacing24)
        ) {

            Row {
                Text(
                    text = stringResource(R.string.order, item.orderNumber),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.weight(Weight.weight1))
                Text(
                    text = formatDate(item.date),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(Modifier.height(Spacer.spacing16))
            Row {
                Text(
                    text = stringResource(R.string.tracking_number),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSecondary
                )
                Spacer(Modifier.width(Spacer.spacing16))
                Text(
                    text = item.trackingNumber,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(Modifier.height(Spacer.spacing16))
            Row {
                Text(
                    text = stringResource(R.string.quantity),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSecondary
                )
                Spacer(Modifier.width(Spacer.spacing16))
                Text(
                    text = item.quantity.toString(),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.weight(Weight.weight1))
                Text(
                    text = stringResource(R.string.subtotal),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSecondary
                )
                Spacer(Modifier.width(Spacer.spacing16))
                Text(
                    text = stringResource(R.string.subtotal_value, item.subtotal.toString()),
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(Modifier.height(Spacer.spacing16))
            Row {
                Text(
                    text = item.status.uppercase(),
                    style = MaterialTheme.typography.headlineSmall,
                    color = when (item.status) {
                        "Pending" -> MaterialTheme.colorScheme.onPrimaryContainer
                        "Canceled" -> MaterialTheme.colorScheme.secondaryContainer
                        "Delivered" -> MaterialTheme.colorScheme.primaryContainer
                        else -> MaterialTheme.colorScheme.onBackground
                    }
                )
                Spacer(Modifier.weight(Weight.weight1))
                if (item.status == stringResource(R.string.pending)) {
                    OutlinedButton(
                        onClick = { onDetailsClick() },
                        shape = Radius.radius24
                    ) {
                        Text(
                            text = stringResource(R.string.details),
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }

            }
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