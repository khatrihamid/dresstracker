package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.CreatedSet
import kotlinx.coroutines.flow.Flow

@Dao
interface CreatedSetDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(createdSet: CreatedSet): Long

    @Update
    suspend fun update(createdSet: CreatedSet)

    @Query("SELECT * FROM created_sets ORDER BY createdDate DESC")
    fun getAllCreatedSets(): Flow<List<CreatedSet>>

    @Query("SELECT * FROM created_sets WHERE batchId = :batchId")
    fun getCreatedSetsByBatch(batchId: Long): Flow<List<CreatedSet>>

    @Query("SELECT SUM(setsCreated) FROM created_sets WHERE batchId = :batchId")
    suspend fun totalSetsCreatedForBatch(batchId: Long): Int?

    @Query("SELECT SUM(metersConsumed) FROM created_sets WHERE batchId = :batchId")
    suspend fun getTotalMetersConsumedForBatch(batchId: Long): Double?

    @Query("SELECT * FROM created_sets WHERE createdSetId = :id")
    suspend fun getById(id: Long): CreatedSet?
}



