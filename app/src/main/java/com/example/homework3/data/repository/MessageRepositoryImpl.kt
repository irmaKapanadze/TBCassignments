package com.example.homework3.data.repository

import com.example.homework3.data.common.HandleResponse
import com.example.homework3.data.common.asResource
import com.example.homework3.data.remote.mapper.toDomain
import com.example.homework3.data.remote.service.MessagesService
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.model.MessageResponse
import com.example.homework3.domain.repository.MessageRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MessageRepositoryImpl @Inject constructor(
    private val handleResponse: HandleResponse,
    private val orderService: MessagesService,

    ) : MessageRepository {
    override fun getMessages(): Flow<Resource<MessageResponse>> {
        return handleResponse.safeApiCall {
            orderService.getMessages()
        }.asResource {
            it.toDomain()
        }
    }
}