package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.repository.RegisterRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val repository: RegisterRepository,
) {

    suspend operator fun invoke(
        name: String,
        email: String,
        gender: String,
        password:String
    ): Result<Unit> {

        return repository.register(
            name = name,
            email = email,
            gender = gender,
            password = password
        )
    }
}