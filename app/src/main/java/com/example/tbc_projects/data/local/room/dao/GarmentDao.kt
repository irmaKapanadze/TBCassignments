package com.example.tbc_projects.data.local.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tbc_projects.data.local.room.entity.GarmentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GarmentDao {

    @Query("SELECT * FROM garments")
    fun getAllGarments(): Flow<List<GarmentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGarments(
        garments: List<GarmentEntity>,
    )

    @Query("DELETE FROM garments")
    suspend fun clearGarments()
}