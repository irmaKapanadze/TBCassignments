package com.example.tbc_projects.data.remote

import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject
import com.example.tbc_projects.data.models.GarmentDto
import kotlinx.coroutines.tasks.await

class ClothesRemoteDataSourceImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
) : ClothesRemoteDataSource {

    override suspend fun getClothes(): List<GarmentDto> {
        return firestore
            .collection("clothes")
            .get()
            .await()
            .documents
            .mapNotNull { it.toObject(GarmentDto::class.java) }
    }
}