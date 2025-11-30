package com.example.homework3.presentation.authentication.log_in_fragment

import com.example.homework3.domain.model.LogInResponse

data class LogInState(
    val isLoading: Boolean = false,
    val data: LogInResponse? = null,
    val error: String? = null
)