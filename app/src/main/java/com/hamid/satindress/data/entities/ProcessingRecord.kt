package com.hamid.satindress.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "processing_records")
data class ProcessingRecord(
    @PrimaryKey(autoGenerate = true) val processId: Long = 0,
    val createdSetId: Long,
    val stage: String, // "SUTARANG", "BANDAHI", "COLORING"
    val qtySent: Int,
    val qtyReceived: Int,
    val workerName: String,
    val startDate: Long,
    val endDate: Long?,
    val cycleDays: Int?,
    val costPerSet: Double,
    val totalAmount: Double,
    val status: String // "PROCESSING" or "COMPLETED"
)




