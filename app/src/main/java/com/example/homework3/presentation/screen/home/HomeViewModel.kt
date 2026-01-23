package com.example.homework3.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.MessageUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.home.mapper.toUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val ordersUseCase: MessageUseCase,
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()) {
    override fun onEvent(event: HomeEvent) {
        when(event){
            is HomeEvent.OnScreenStart -> startTheScreen()
            is HomeEvent.OnSearchFullName -> {
                //...
            }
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
                                messages = result.data.messages.map{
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
