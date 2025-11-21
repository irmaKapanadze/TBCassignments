package com.example.homework3.presentation.authentication.home_page_fragment

import kotlinx.coroutines.flow.asSharedFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.repositories.HomeFragmentRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.asStateFlow
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import javax.inject.Inject
import com.example.homework3.data.common.Resource
import kotlinx.coroutines.flow.update

@HiltViewModel
class HomeFragmentViewModel @Inject constructor(private val repository: HomeFragmentRepository) :
    ViewModel() {
    private val _state = MutableStateFlow(HomeState())
    val state = _state.asStateFlow()

    private val _sideEffect = MutableSharedFlow<HomeSideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()

    init {
        loadUsers()
    }

    private fun loadUsers() {
        viewModelScope.launch {
            repository.getUsers().collect { resource ->
                when (resource) {
                    is Resource.Loader -> {
                        _state.update { it.copy(isLoading = resource.isLoading) }
                    }

                    is Resource.Success -> {
                        _state.update { it.copy(users = resource.data.data) }
                    }

                    is Resource.Error -> {
                        _sideEffect.emit(HomeSideEffect.ShowError(resource.errorMessage))
                    }
                }
            }
        }
    }
}
