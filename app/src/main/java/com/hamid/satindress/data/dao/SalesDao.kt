package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.Sale
import kotlinx.coroutines.flow.Flow

@Dao
interface SalesDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(sale: Sale): Long

    @Update
    suspend fun update(sale: Sale)

    @Delete
    suspend fun delete(sale: Sale)

    @Query("SELECT * FROM sales ORDER BY saleDate DESC")
    fun getAllSales(): Flow<List<Sale>>

    @Query("SELECT * FROM sales WHERE createdSetId = :createdSetId")
    fun getSalesByCreatedSet(createdSetId: Long): Flow<List<Sale>>

    @Query("SELECT * FROM sales WHERE status = :status")
    fun getSalesByStatus(status: String): Flow<List<Sale>>

    @Query("SELECT * FROM sales WHERE saleId = :id")
    suspend fun getById(id: Long): Sale?
}



