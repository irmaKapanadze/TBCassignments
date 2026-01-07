package com.example.homework3.presentation.screen.home

import com.example.homework3.domain.use_case.user.GetUsersUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.home.mapper.toPresentation

class HomeViewModel(
    private val getUsersUseCase: GetUsersUseCase,
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()) {
    override fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.OnProfileInfoButtonClick -> {
                emitSideEffect(HomeSideEffect.NavigateToProfile)
            }
        }
    }
}

