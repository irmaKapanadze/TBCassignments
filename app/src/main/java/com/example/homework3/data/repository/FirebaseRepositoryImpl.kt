package com.example.homework3.data.repository

import android.net.Uri
import com.example.homework3.data.common.HandleFirebase
import com.example.homework3.domain.repository.FirebaseRepository
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import com.example.homework3.domain.common.Resource

class FirebaseRepositoryImpl @Inject constructor(
    private val storage: FirebaseStorage,
    private val handleFirebase: HandleFirebase,
) : FirebaseRepository {
    override suspend fun uploadImage(localUri: Uri): Flow<Resource<String>> {
        return handleFirebase.safeCall {

            val ref = storage.reference
                .child("images/${System.currentTimeMillis()}.jpg")

            ref.putFile(localUri).await()
            ref.downloadUrl.await().toString()
        }
    }
}