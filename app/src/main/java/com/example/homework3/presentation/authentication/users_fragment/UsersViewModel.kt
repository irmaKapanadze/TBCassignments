package com.example.homework3.presentation.authentication.users_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import com.example.homework3.presentation.authentication.users_fragment.mapper.toPresentation
import com.example.homework3.domain.usecase.GetUsersUseCase
import kotlinx.coroutines.flow.map

@HiltViewModel
class UsersViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {
    val usersFlow = getUsersUseCase()
        .map { pagingData -> pagingData.toPresentation() }
        .cachedIn(viewModelScope)
}