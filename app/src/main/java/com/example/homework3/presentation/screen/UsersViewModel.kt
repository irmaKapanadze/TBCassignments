package com.example.homework3.presentation.screen

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.use_case.ClearUsersUseCase
import com.example.homework3.domain.use_case.GetUsersUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UsersViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
    private val clearCacheUseCase: ClearUsersUseCase,
) : BaseViewModel<UsersState>(UsersState()) {
    fun onEvent(event: UsersEvent) {
        when (event) {
            is UsersEvent.LoadUsers -> loadUsers()
            is UsersEvent.ClearCache -> clearCache()
        }
    }

    private fun loadUsers() {
        viewModelScope.launch {
            getUsersUseCase().collect { resource ->
                when (resource) {
                    is Resource.Loader -> updateState { copy(isLoading = resource.isLoading) }
                    is Resource.Success -> updateState {
                        copy(
                            users = resource.data.toPresentation(),
                            isLoading = false,
                            error = null
                        )
                    }
                    is Resource.Error -> updateState {
                        copy(
                            isLoading = false,
                            error = resource.errorMessage
                        )
                    }
                }
            }
        }
    }

    private fun clearCache() {
        viewModelScope.launch {
            clearCacheUseCase()
        }
    }
}
