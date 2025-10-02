package com.hamid.satindress.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.hamid.satindress.data.entities.Purchase
import kotlinx.coroutines.flow.Flow

@Dao
interface PurchaseDao {
    @Insert
    suspend fun insert(purchase: Purchase)

    @Query("SELECT * FROM purchases ORDER BY date DESC")
    fun getAllPurchases(): Flow<List<Purchase>>
}
