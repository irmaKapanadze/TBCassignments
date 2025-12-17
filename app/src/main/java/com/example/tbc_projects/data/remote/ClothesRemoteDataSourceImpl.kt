package com.example.tbc_projects.data.remote

import android.util.Log
import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject
import com.example.tbc_projects.data.models.GarmentDto
import kotlinx.coroutines.tasks.await

class ClothesRemoteDataSourceImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
) : ClothesRemoteDataSource {
    override suspend fun getClothes(): List<GarmentDto> {
        val snapshot = firestore.collection("clothes").get().await()
        return snapshot.documents.mapNotNull { doc ->
            doc.toObject(GarmentDto::class.java)
                ?.copy(id = doc.id)
        }
    }
}