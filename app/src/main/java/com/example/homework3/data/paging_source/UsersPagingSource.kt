package com.example.homework3.data.paging_source

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.homework3.data.network.services.UserService
import com.example.homework3.domain.model.GetUsers
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.repository.UserRepository
import com.example.homework3.domain.usecase.GetUsersUseCase

class UsersPagingSource(private val service: UserService) : PagingSource<Int, GetUsers.GetUser>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, GetUsers.GetUser> {
        return try {
            val page = params.key ?: 1
            val response = service.getUsers(page)
            val data = response.body()?.data?.map { u ->
                GetUsers.GetUser(
                    id = u.id,
                    email = u.email,
                    firstName = u.firstName,
                    lastName = u.lastName,
                    avatar = u.avatar
                )
            } ?: emptyList()

            LoadResult.Page(
                data = data,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (data.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, GetUsers.GetUser>): Int? = null
}