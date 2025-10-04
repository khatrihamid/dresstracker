package com.hamid.satindress.data

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "satindress_db"
        ).build()
    }

    @Provides
    fun provideClothBatchDao(db: AppDatabase) = db.clothBatchDao()

    @Provides
    fun provideSetTemplateDao(db: AppDatabase) = db.setTemplateDao()

    @Provides
    fun provideCreatedSetDao(db: AppDatabase) = db.createdSetDao()

    @Provides
    fun provideProcessingDao(db: AppDatabase) = db.processingDao()

    @Provides
    fun provideLossDao(db: AppDatabase) = db.lossDao()

    @Provides
    fun provideSalesDao(db: AppDatabase) = db.salesDao()

    @Provides
    fun providePaymentDao(db: AppDatabase) = db.paymentDao()

    @Provides
    fun provideReceiptDao(db: AppDatabase) = db.receiptDao()
}