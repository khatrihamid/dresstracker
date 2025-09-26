package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.ClothBatch
import kotlinx.coroutines.flow.Flow

@Dao
interface ClothBatchDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(batch: ClothBatch): Long

    @Query("SELECT * FROM cloth_batches ORDER BY purchaseDate DESC")
    fun getAllBatches(): Flow<List<ClothBatch>>

    @Query("SELECT * FROM cloth_batches WHERE batchId = :id")
    suspend fun getById(id: Long): ClothBatch?
}
