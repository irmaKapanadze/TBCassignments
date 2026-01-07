package com.example.homework3.presentation.screen.register.mapper

import com.example.homework3.domain.model.register.RegisterRequest
import com.example.homework3.presentation.screen.register.model.RegisterRequestUi

fun RegisterRequestUi.toDomain(): RegisterRequest {
    return RegisterRequest(
        email = this.email,
        password = this.password,
        username = this.username,
        password2 = this.password2
    )
}
