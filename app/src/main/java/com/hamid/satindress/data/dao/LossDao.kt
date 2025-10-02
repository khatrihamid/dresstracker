package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.LossRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface LossDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(loss: LossRecord): Long

    @Update
    suspend fun update(loss: LossRecord)

    @Delete
    suspend fun delete(loss: LossRecord)

    @Query("SELECT * FROM loss_records ORDER BY lossDate DESC")
    fun getAllLosses(): Flow<List<LossRecord>>

    @Query("SELECT * FROM loss_records WHERE createdSetId = :createdSetId")
    fun getLossesByCreatedSet(createdSetId: Long): Flow<List<LossRecord>>

    @Query("SELECT SUM(lossSets) FROM loss_records WHERE createdSetId = :createdSetId")
    suspend fun getTotalLossSetsForCreatedSet(createdSetId: Long): Int?

    @Query("SELECT SUM(lossMeters) FROM loss_records WHERE createdSetId = :createdSetId")
    suspend fun getTotalLossMetersForCreatedSet(createdSetId: Long): Double?
}



