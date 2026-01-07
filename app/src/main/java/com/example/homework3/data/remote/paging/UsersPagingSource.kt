package com.example.homework3.data.remote.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.homework3.data.remote.model.user.UserDto
import com.example.homework3.data.remote.service.user.UserService
import javax.inject.Inject

class UsersPagingSource @Inject constructor(
    private val userService: UserService,
) : PagingSource<Int, UserDto>() {

    override suspend fun load(
        params: LoadParams<Int>,
    ): LoadResult<Int, UserDto> {
        return try {
            val page = params.key ?: 1
            val response = userService.getUsers(page)
            LoadResult.Page(
                data = response.data,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (page < response.totalPages) page + 1 else null
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(
        state: PagingState<Int, UserDto>,
    ): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}