package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.CreatedSet
import kotlinx.coroutines.flow.Flow

@Dao
interface CreatedSetDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(createdSet: CreatedSet): Long

    @Query("SELECT * FROM created_sets ORDER BY createdDate DESC")
    fun getAllCreatedSets(): Flow<List<CreatedSet>>
}
