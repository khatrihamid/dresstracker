package com.hamid.satindress.data

import com.hamid.satindress.data.entities.*
import kotlinx.coroutines.flow.Flow

class DataRepository(private val db: AppDatabase) {

    fun getAllBatches(): Flow<List<ClothBatch>> = db.clothBatchDao().getAllBatches()
    suspend fun insertBatch(batch: ClothBatch) = db.clothBatchDao().insert(batch)

    fun getAllTemplates(): Flow<List<SetTemplate>> = db.setTemplateDao().getAllTemplates()
    suspend fun insertTemplate(template: SetTemplate) = db.setTemplateDao().insert(template)

    fun getAllCreatedSets(): Flow<List<CreatedSet>> = db.createdSetDao().getAllCreatedSets()
    suspend fun insertCreatedSet(cs: CreatedSet) = db.createdSetDao().insert(cs)

    fun getActiveProcessing(): Flow<List<ProcessingRecord>> = db.processingDao().getActiveProcessing()
    suspend fun insertProcessing(pr: ProcessingRecord) = db.processingDao().insert(pr)
    suspend fun updateProcessing(pr: ProcessingRecord) = db.processingDao().update(pr)

    fun getAllLosses(): Flow<List<LossRecord>> = db.lossDao().getAllLosses()
    suspend fun insertLoss(loss: LossRecord) = db.lossDao().insert(loss)

    fun getAllSales(): Flow<List<Sale>> = db.salesDao().getAllSales()
    suspend fun insertSale(s: Sale) = db.salesDao().insert(s)

    fun getAllPayments(): Flow<List<Payment>> = db.paymentDao().getAllPayments()
    suspend fun insertPayment(p: Payment) = db.paymentDao().insert(p)

    fun getAllReceipts(): Flow<List<Receipt>> = db.receiptDao().getAllReceipts()
    suspend fun insertReceipt(r: Receipt) = db.receiptDao().insert(r)
}
