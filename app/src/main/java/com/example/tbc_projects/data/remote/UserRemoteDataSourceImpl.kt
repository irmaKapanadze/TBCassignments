package com.example.tbc_projects.data.remote

import com.example.tbc_projects.data.models.UserDto
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class UserRemoteDataSourceImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
) : UserRemoteDataSource {
    override suspend fun createUser(
        uid: String,
        name: String,
        email: String,
        gender: String,
    ) {
        val userData = hashMapOf(
            "name" to name,
            "email" to email,
            "gender" to gender,
            "createdAt" to FieldValue.serverTimestamp()
        )
        firestore.collection("users").document(uid).set(userData).await()
    }
    override suspend fun getUser(uid: String): UserDto {
        val snapshot = firestore
            .collection("users")
            .document(uid)
            .get()
            .await()

        val name = snapshot.getString("name") ?: ""
        val email = snapshot.getString("email") ?: ""
        val gender = snapshot.getString("gender") ?: ""
        val password=snapshot.getString("password")?:""

        return UserDto(
            name = name,
            email = email,
            gender = gender,
            password = password
        )
    }

    override suspend fun deleteUser(uid: String) {
        firestore.collection("users")
            .document(uid)
            .delete()
            .await()
    }
}