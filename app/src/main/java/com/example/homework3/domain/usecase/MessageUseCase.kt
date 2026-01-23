package com.example.homework3.domain.usecase

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.MessageResponse
import com.example.homework3.domain.repository.MessageRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MessageUseCase @Inject constructor(private val repository: MessageRepository) {
    operator fun invoke(): Flow<Resource<MessageResponse>> {
        return repository.getMessages()
    }
}