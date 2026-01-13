package com.example.homework3.domain.repository

import android.net.Uri
import com.example.homework3.domain.common.Resource
import kotlinx.coroutines.flow.Flow


interface FirebaseRepository {
    suspend fun uploadImage(localUri: Uri): Flow<Resource<String>>
}