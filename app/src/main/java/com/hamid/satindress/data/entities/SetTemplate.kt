package com.hamid.satindress.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "set_templates")
data class SetTemplate(
    @PrimaryKey(autoGenerate = true) val templateId: Long = 0,
    val name: String,
    val clothType: String,
    val metersPerSet: Double,
    val partsDescription: String? = null
)

