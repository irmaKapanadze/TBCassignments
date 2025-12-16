package com.example.tbc_projects.data.services

import com.example.tbc_projects.data.models.CityWeatherDto
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class FirebaseCityService @Inject constructor(
    private val firestore: FirebaseFirestore,
) {
    suspend fun fetchCities(): List<CityWeatherDto> {
        return firestore
            .collection("cities")
            .get()
            .await()
            .documents
            .mapNotNull { document ->
                document
                    .toObject(CityWeatherDto::class.java)
                    ?.copy(id = document.id)
            }
    }
}