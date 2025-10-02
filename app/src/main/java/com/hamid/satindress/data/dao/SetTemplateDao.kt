package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.SetTemplate
import kotlinx.coroutines.flow.Flow

@Dao
interface SetTemplateDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(template: SetTemplate): Long

    @Update
    suspend fun update(template: SetTemplate)

    @Delete
    suspend fun delete(template: SetTemplate)

    @Query("SELECT * FROM set_templates ORDER BY name ASC")
    fun getAllTemplates(): Flow<List<SetTemplate>>

    @Query("SELECT * FROM set_templates WHERE templateId = :id")
    suspend fun getById(id: Long): SetTemplate?

    @Query("SELECT * FROM set_templates WHERE clothType = :clothType")
    fun getTemplatesByClothType(clothType: String): Flow<List<SetTemplate>>
}



