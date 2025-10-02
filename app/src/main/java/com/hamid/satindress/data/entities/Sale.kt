package com.hamid.satindress.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "sales")
data class Sale(
    @PrimaryKey(autoGenerate = true) val saleId: Long = 0,
    val createdSetId: Long,
    val saleDate: Long,
    val customerName: String,
    val qtySold: Int,
    val unitPrice: Double,
    val totalAmount: Double,
    val status: String // "PENDING" or "RECEIVED"
)

