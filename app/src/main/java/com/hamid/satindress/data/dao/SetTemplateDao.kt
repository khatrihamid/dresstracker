package com.hamid.satindress.data.dao

import androidx.room.*
import com.hamid.satindress.data.entities.SetTemplate
import kotlinx.coroutines.flow.Flow

@Dao
interface SetTemplateDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(template: SetTemplate): Long

    @Query("SELECT * FROM set_templates ORDER BY name ASC")
    fun getAllTemplates(): Flow<List<SetTemplate>>
}
