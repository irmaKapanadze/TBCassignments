package com.example.homework3.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.TourUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.home.mapper.toUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val tourUseCase: TourUseCase,
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()) {

    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.LoadTours -> loadTours()
            is HomeEvent.OnPageChanged ->updateState{copy(currentPage=event.page)}
        }
    }

    fun loadTours() {
        viewModelScope.launch {
            tourUseCase().collect { result ->
                when (result) {
                    is Resource.Error -> {
                        updateState { copy(isLoading = false) }
                        emitSideEffect(HomeSideEffect.ShowError(result.errorMessage))
                    }

                    is Resource.Loader -> {
                        updateState { copy(isLoading = result.isLoading) }
                    }

                    is Resource.Success -> {
                        updateState {
                            copy(isLoading = false, tours = result.data.map {
                                it.toUi()
                            })
                        }
                    }
                }
            }
        }
    }
}
