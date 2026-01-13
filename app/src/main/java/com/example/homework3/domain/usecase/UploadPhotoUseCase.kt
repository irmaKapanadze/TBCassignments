package com.example.homework3.domain.usecase

import android.net.Uri
import com.example.homework3.domain.common.Resource
import com.example.homework3.domain.repository.FirebaseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UploadPhotoUseCase @Inject constructor(
    private val repo: FirebaseRepository,
) {
    suspend operator fun invoke(uri: Uri): Flow<Resource<String>> {
        return repo.uploadImage(uri)
    }
}