package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.Payment
import kotlinx.coroutines.flow.Flow

@Dao
interface PaymentDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(payment: Payment): Long

    @Update
    suspend fun update(payment: Payment)

    @Delete
    suspend fun delete(payment: Payment)

    @Query("SELECT * FROM payments ORDER BY date DESC")
    fun getAllPayments(): Flow<List<Payment>>

    @Query("SELECT * FROM payments WHERE partyType = :partyType ORDER BY date DESC")
    fun getPaymentsByPartyType(partyType: String): Flow<List<Payment>>

    @Query("SELECT * FROM payments WHERE partyName = :partyName ORDER BY date DESC")
    fun getPaymentsByPartyName(partyName: String): Flow<List<Payment>>

    @Query("SELECT * FROM payments WHERE partyType = 'WORKER' AND partyName = :workerName ORDER BY date DESC")
    fun getPaymentsForWorker(workerName: String): Flow<List<Payment>>

    @Query("SELECT * FROM payments WHERE paymentId = :id")
    suspend fun getById(id: Long): Payment?

    @Query("SELECT DISTINCT partyName FROM payments WHERE partyType = :partyType")
    suspend fun getDistinctPartyNames(partyType: String): List<String>
}



