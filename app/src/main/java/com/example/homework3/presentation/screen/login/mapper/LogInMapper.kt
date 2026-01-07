package com.example.homework3.presentation.screen.login.mapper

import com.example.homework3.domain.model.login.LogInRequest
import com.example.homework3.presentation.screen.login.model.LogInRequestUi

fun LogInRequestUi.toDomain(): LogInRequest {
    return LogInRequest(
        email = this.email,
        password = this.password
    )
}