package com.example.homework3.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.OrderUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.home.mapper.toUi
import com.example.homework3.presentation.screen.home.model.OrderUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val ordersUseCase: OrderUseCase,
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()) {
    private var allOrders: List<OrderUi> = emptyList()
    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnScreenStart -> startTheScreen()
            is HomeEvent.OnDetailsClick -> {
                updateState {
                    copy(
                        showBottomSheet = true,
                        selectedOrder = event.orderId
                    )
                }
            }

            is HomeEvent.OnStatusChange -> {
                changeOrderStatus(
                    orderId = event.orderId,
                    newStatus = event.newStatus
                )
            }

            is HomeEvent.OnStatusSelected -> {
                filterOrders(event.status)
            }

            is HomeEvent.CloseBottomSheet -> {
                updateState {
                    copy(showBottomSheet = false)
                }
            }

            is HomeEvent.OnTempStatusSelected -> {
                updateState {
                    copy(tempSelectedStatus = event.status)
                }
            }

            HomeEvent.Refresh -> startTheScreen()
        }
    }

    private fun startTheScreen() {
        viewModelScope.launch {
            ordersUseCase().collect { result ->
                when (result) {
                    is Resource.Error -> {
                        emitSideEffect(
                            HomeSideEffect.ShowError(
                                result.errorMessage
                            )
                        )
                    }

                    is Resource.Loader -> {
                        updateState {
                            copy(isLoading = result.isLoading)
                        }
                    }

                    is Resource.Success -> {
                        val remoteOrders = result.data.data.map { it.toUi() }
                        if (allOrders.isEmpty()) {
                            allOrders = remoteOrders
                        }

                        updateState {
                            copy(
                                isLoading = false,
                                orders = allOrders.filter {
                                    it.status == state.value.selectedStatus
                                }
                            )
                        }
                    }
                }
            }
        }
    }


    private fun filterOrders(status: String) {

        val filtered = allOrders.filter {
            it.status.equals(status, ignoreCase = true)
        }

        updateState {
            copy(
                selectedStatus = status,
                orders = filtered
            )
        }
    }

    private fun changeOrderStatus(
        orderId: String,
        newStatus: String,
    ) {

        allOrders = allOrders.map { order ->
            if (order.trackingNumber == orderId) {
                order.copy(status = newStatus)
            } else order
        }
        updateState {
            copy(
                showBottomSheet = false,
                tempSelectedStatus = "",
                selectedOrder = ""
            )
        }
        filterOrders(state.value.selectedStatus)
    }
}
