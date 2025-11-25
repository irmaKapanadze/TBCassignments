package com.example.homework3.data.repositories

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.homework3.data.network.UserPagingSource
import com.example.homework3.data.network.models.UserDto
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import com.example.homework3.data.network.services.UserService

class HomeFragmentRepository @Inject constructor(private val userService: UserService) {
    fun getUsersWithPaging(): Flow<PagingData<UserDto>> {
        return Pager(
            config = PagingConfig(
                pageSize = 6,
                enablePlaceholders = true
            ),
            pagingSourceFactory = {
                UserPagingSource(api = userService)
            }
        ).flow
    }
}