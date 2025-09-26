package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.Payment
import kotlinx.coroutines.flow.Flow

@Dao
interface PaymentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(payment: Payment): Long

    @Query("SELECT * FROM payments ORDER BY date DESC")
    fun getAllPayments(): Flow<List<Payment>>

    @Query("SELECT * FROM payments WHERE partyType = 'WORKER' AND partyName = :workerName ORDER BY date DESC")
    fun getPaymentsForWorker(workerName: String): Flow<List<Payment>>
}
