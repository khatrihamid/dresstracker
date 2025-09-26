package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.ProcessingRecord
import kotlinx.coroutines.flow.Flow

@Dao
interface ProcessingDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: ProcessingRecord): Long

    @Update
    suspend fun update(record: ProcessingRecord)

    @Query("SELECT * FROM processing_records WHERE status = 'PROCESSING' ORDER BY startDate ASC")
    fun getActiveProcessing(): Flow<List<ProcessingRecord>>

    @Query("SELECT * FROM processing_records WHERE status = 'COMPLETED' ORDER BY endDate DESC")
    fun getCompletedProcessing(): Flow<List<ProcessingRecord>>

    @Query("SELECT * FROM processing_records WHERE workerName = :workerName AND status = 'COMPLETED'")
    fun getCompletedByWorker(workerName: String): Flow<List<ProcessingRecord>>
}
