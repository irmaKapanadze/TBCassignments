package com.example.homework3.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.OrderUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.home.mapper.toUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val ordersUseCase: OrderUseCase,
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()) {
    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.OnScreenStart -> startTheScreen()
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
                        updateState {
                            copy(
                                isLoading = false,
                                orders = result.data.data.map {
                                    it.toUi()
                                }
                            )
                        }
                    }

                }
            }
        }
    }
}
