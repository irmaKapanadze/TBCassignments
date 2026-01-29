package com.example.homework3.presentation.screen.home

import androidx.lifecycle.viewModelScope
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.usecase.post.PostUseCase
import com.example.homework3.domain.usecase.story.StoryUseCase
import com.example.homework3.presentation.common.BaseViewModel
import com.example.homework3.presentation.screen.home.mapper.post.toPresentation
import com.example.homework3.presentation.screen.home.mapper.story.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    val storyUseCase: StoryUseCase,
    val postUseCase: PostUseCase,
) : BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()) {
    override fun onEvent(event: HomeEvent) {
        when (event) {
            HomeEvent.LoadScreen -> loadScreen()
            is HomeEvent.OnCommentChange -> updateState{copy(comment=event.comment)}
        }
    }

    private fun loadScreen() {
        viewModelScope.launch {
            postUseCase().collect { result ->
                when (result) {
                    is Resource.Loader -> {
                        updateState {
                            copy(isLoading = result.isLoading)
                        }
                    }

                    is Resource.Success -> {
                        updateState {
                            copy(
                                isLoading = false,
                                posts = result.data.map { it.toPresentation() }
                            )
                        }
                    }

                    is Resource.Error -> {
                        updateState {
                            copy(
                                isLoading = false
                            )
                        }
                        emitSideEffect(HomeSideEffect.ShowError(result.errorMessage))
                    }
                }
            }
        }
        viewModelScope.launch {
            storyUseCase().collect { result ->
                when (result) {
                    is Resource.Loader -> {
                        updateState {
                            copy(isLoading = result.isLoading)
                        }
                    }

                    is Resource.Success -> {
                        updateState {
                            copy(
                                isLoading = false,
                                stories = result.data.map { it.toPresentation() }
                            )
                        }
                    }

                    is Resource.Error -> {
                        updateState {
                            copy(
                                isLoading = false
                            )
                        }
                        emitSideEffect(HomeSideEffect.ShowError(result.errorMessage))
                    }
                }
            }
        }
    }
}

