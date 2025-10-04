package com.hamid.satindress.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.hamid.satindress.data.dao.ClothBatchDao
import com.hamid.satindress.data.dao.CreatedSetDao
import com.hamid.satindress.data.dao.LossDao
import com.hamid.satindress.data.dao.PaymentDao
import com.hamid.satindress.data.dao.ProcessingDao
import com.hamid.satindress.data.dao.ReceiptDao
import com.hamid.satindress.data.dao.SalesDao
import com.hamid.satindress.data.dao.SetTemplateDao
import com.hamid.satindress.data.entities.ClothBatch
import com.hamid.satindress.data.entities.CreatedSet
import com.hamid.satindress.data.entities.LossRecord
import com.hamid.satindress.data.entities.Payment
import com.hamid.satindress.data.entities.ProcessingRecord
import com.hamid.satindress.data.entities.Receipt
import com.hamid.satindress.data.entities.Sale
import com.hamid.satindress.data.entities.SetTemplate
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Database(
    entities = [
        ClothBatch::class,
        SetTemplate::class,
        CreatedSet::class,
        ProcessingRecord::class,
        LossRecord::class,
        Sale::class,
        Payment::class,
        Receipt::class,
               ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun clothBatchDao(): ClothBatchDao
    abstract fun setTemplateDao(): SetTemplateDao
    abstract fun createdSetDao(): CreatedSetDao
    abstract fun processingDao(): ProcessingDao
    abstract fun lossDao(): LossDao
    abstract fun salesDao(): SalesDao
    abstract fun paymentDao(): PaymentDao
    abstract fun receiptDao(): ReceiptDao
}




