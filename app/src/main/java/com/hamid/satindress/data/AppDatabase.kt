package com.hamid.satindress.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.hamid.satindress.data.dao.*
import com.hamid.satindress.data.entities.*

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




