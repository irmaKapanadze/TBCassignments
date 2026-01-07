package com.example.homework3.presentation.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.example.homework3.domain.use_case.user.GetUsersUseCase
import com.example.homework3.presentation.screen.home.mapper.toPresentation
import com.example.homework3.presentation.screen.home.model.UserUi
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {
    private val _sideEffect = Channel<HomeSideEffect>(Channel.BUFFERED)
    val sideEffect: Flow<HomeSideEffect> = _sideEffect.receiveAsFlow()
    val users: Flow<PagingData<UserUi>> =
        getUsersUseCase()
            .map { pagingData ->
                pagingData.map { user ->
                    user.toPresentation()
                }
            }
            .cachedIn(viewModelScope)
    fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.OnProfileInfoButtonClick -> {
                emitSideEffect(HomeSideEffect.NavigateToProfile)
            }
        }
    }
    private fun emitSideEffect(effect: HomeSideEffect) {
        viewModelScope.launch {
            _sideEffect.send(effect)
        }
    }
}