package com.hamid.satindress.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "purchase")
data class Purchase(
    @PrimaryKey(autoGenerate = true) val paymentId: Long = 0,
    val partyType: String, // "WORKER" or "SUPPLIER"
    val partyName: String,
    val referenceProcessId: Long?,
    val amount: Double,
    val date: Long,
    val mode: String,  // "CASH", "UPI", etc
    val notes: String? = null
)

