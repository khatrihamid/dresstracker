package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.LossRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface LossDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(loss: LossRecord): Long

    @Query("SELECT * FROM loss_records ORDER BY lossDate DESC")
    fun getAllLosses(): Flow<List<LossRecord>>
}
