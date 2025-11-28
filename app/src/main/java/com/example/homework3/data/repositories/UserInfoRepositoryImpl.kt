package com.example.homework3.data.repositories

import androidx.datastore.core.DataStore
import com.example.homework3.data.datastore.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import javax.inject.Inject
import java.io.IOException

class UserInfoRepositoryImpl @Inject constructor(private val datastore: DataStore<UserPreferences>) :
    UserInfoRepository {
    override val userPreferencesFlow: Flow<UserPreferences>
        get() = datastore.data.catch { exception ->
            if (exception is IOException) {
                emit(UserPreferences.getDefaultInstance())
            } else {
                throw exception
            }
        }

    override suspend fun updateUserInfo(
        name: String,
        lastName: String,
        email: String
    ) {
        datastore.updateData { currentUserPreferences ->
            currentUserPreferences.toBuilder().setName(name).setLastName(lastName).setEmail(email)
                .build()
        }
    }

}