package com.hamid.satindress.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "loss_records")
data class LossRecord(
    @PrimaryKey(autoGenerate = true) val lossId: Long = 0,
    val createdSetId: Long,
    val lossDate: Long,
    val lossSets: Int,
    val lossMeters: Double,
    val reason: String
)

