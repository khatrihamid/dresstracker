package com.hamid.satindress.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "receipts")
data class Receipt(
    @PrimaryKey(autoGenerate = true) val receiptId: Long = 0,
    val customerName: String,
    val referenceSaleId: Long,
    val amount: Double,
    val date: Long,
    val mode: String,
    val notes: String? = null
)
