package com.hamid.satindress.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "created_sets")
data class CreatedSet(
    @PrimaryKey(autoGenerate = true) val createdSetId: Long = 0,
    val batchId: Long,
    val templateId: Long,
    val setsCreated: Int,
    val metersConsumed: Double,
    val leftoverMetersAfterCreation: Double,
    val createdDate: Long
)

