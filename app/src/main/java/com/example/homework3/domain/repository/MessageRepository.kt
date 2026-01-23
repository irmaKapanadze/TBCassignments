package com.example.homework3.domain.repository

import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.MessageResponse
import kotlinx.coroutines.flow.Flow

interface MessageRepository {
    fun getMessages(): Flow<Resource<MessageResponse>>
}