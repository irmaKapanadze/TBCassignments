package com.example.homework3.presentation.authentication.home_page_fragment

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.example.homework3.data.repositories.HomeFragmentRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.homework3.data.network.models.UserDto
import androidx.paging.PagingData

@HiltViewModel
class HomeFragmentViewModel @Inject constructor(private val repository: HomeFragmentRepository) :
    ViewModel() {
    val usersFlow: Flow<PagingData<UserDto>> = repository.getUsersWithPaging()
        .cachedIn(viewModelScope)
}

