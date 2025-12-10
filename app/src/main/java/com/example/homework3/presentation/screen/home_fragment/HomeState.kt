package com.example.homework3.presentation.screen.home_fragment

import com.example.homework3.presentation.screen.home_fragment.models.PostPresentation
import com.example.homework3.presentation.screen.home_fragment.models.StoryPresentation

data class HomeState(
    val isLoading: Boolean = false,
    val posts: List<PostPresentation> = emptyList(),
    val stories: List<StoryPresentation> = emptyList(),
    val error: String? = null
)