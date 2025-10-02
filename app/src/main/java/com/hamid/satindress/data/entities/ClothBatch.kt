package com.hamid.satindress.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cloth_batches")
data class ClothBatch(
    @PrimaryKey(autoGenerate = true) val batchId: Long = 0,
    val supplierName: String,
    val clothType: String,
    val purchaseDate: Long,  // epoch millis
    val metersPurchased: Double,
    val ratePerMeter: Double,
    val totalCost: Double,
    val paymentStatus: String // "PAID" or "PENDING"
)

