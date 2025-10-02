package com.hamid.satindress.di

import android.content.Context
import androidx.room.Room
import com.hamid.satindress.data.AppDatabase
import com.hamid.satindress.data.DataRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(appContext: Context): AppDatabase =
        Room.databaseBuilder(
            appContext,
            AppDatabase::class.java,
            "satindress_db"
        )
        .fallbackToDestructiveMigration()
        .build()

    @Provides
    @Singleton
    fun provideDataRepository(database: AppDatabase): DataRepository =
        DataRepository(database)
}
