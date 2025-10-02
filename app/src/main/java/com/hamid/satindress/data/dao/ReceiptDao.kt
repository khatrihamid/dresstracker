package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.Receipt
import kotlinx.coroutines.flow.Flow

@Dao
interface ReceiptDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(receipt: Receipt): Long

    @Update
    suspend fun update(receipt: Receipt)

    @Delete
    suspend fun delete(receipt: Receipt)

    @Query("SELECT * FROM Receipt ORDER BY date DESC")
    fun getAllReceipts(): Flow<List<Receipt>>

    @Query("SELECT * FROM Receipt WHERE partyType = :partyType")
    fun getReceiptsByPartyType(partyType: String): Flow<List<Receipt>>

    @Query("SELECT * FROM Receipt WHERE partyName = :partyName")
    fun getReceiptsByPartyName(partyName: String): Flow<List<Receipt>>

    @Query("SELECT * FROM Receipt WHERE paymentId = :id")
    suspend fun getById(id: Long): Receipt?
}



