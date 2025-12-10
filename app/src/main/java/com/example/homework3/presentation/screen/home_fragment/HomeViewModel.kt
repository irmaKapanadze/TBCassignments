package com.example.homework3.presentation.screen.home_fragment

import androidx.lifecycle.viewModelScope
import com.example.homework3.NetworkManager
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.GetPostsUseCase
import com.example.homework3.domain.usecase.GetStoriesUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.home_fragment.mappers.toPresentation
import com.example.homework3.presentation.screen.home_fragment.mappers.toPresentation1
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val postsUseCase: GetPostsUseCase,
    private val storiesUseCase: GetStoriesUseCase,
    private val networkManager: NetworkManager
) : BaseViewModel<HomeState>(HomeState()) {
    val isOnline = networkManager.isOnline
    init {
        loadStories()
        loadPosts()

    }

    private fun loadStories() {
        viewModelScope.launch {
            storiesUseCase().collect { resource ->
                when (resource) {

                    is Resource.Loader -> updateState { copy(isLoading = resource.isLoading) }

                    is Resource.Success -> updateState {
                        copy(stories = resource.data.map { it.toPresentation() })
                    }

                    is Resource.Error -> updateState {
                        copy(error = resource.errorMessage)
                    }
                }
            }
        }
    }

    private fun loadPosts() {
        viewModelScope.launch {
            postsUseCase().collect { resource ->
                when (resource) {

                    is Resource.Loader -> updateState { copy(isLoading = resource.isLoading) }

                    is Resource.Success -> updateState {
                        copy(posts = resource.data.map {it.toPresentation1() })
                    }

                    is Resource.Error -> updateState {
                        copy(error = resource.errorMessage)
                    }
                }
            }
        }
    }
}