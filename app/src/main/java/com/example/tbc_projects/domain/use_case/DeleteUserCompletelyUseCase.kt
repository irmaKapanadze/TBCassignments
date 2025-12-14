package com.example.tbc_projects.domain.use_case

import com.example.tbc_projects.domain.repository.RegisterRepository
import javax.inject.Inject

class DeleteUserCompletelyUseCase @Inject constructor(
private val repository: RegisterRepository){
    suspend operator fun invoke(): Result<Unit> {
        return repository.rollbackRegistration()
    }
}