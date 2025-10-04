package com.hamid.satindress.data

import com.hamid.satindress.data.entities.*
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DataRepository @Inject constructor(
    private val db: AppDatabase
) {

    // ClothBatch operations
    fun getAllBatches(): Flow<List<ClothBatch>> = db.clothBatchDao().getAllBatches()
    suspend fun insertBatch(batch: ClothBatch) = db.clothBatchDao().insert(batch)
    suspend fun updateBatch(batch: ClothBatch) = db.clothBatchDao().update(batch)
    suspend fun getBatchById(id: Long) = db.clothBatchDao().getById(id)
    suspend fun getTotalMetersPurchased() = db.clothBatchDao().totalMetersPurchased()
    suspend fun getAllClothTypes() = db.clothBatchDao().getAllClothTypes()

    // SetTemplate operations
    fun getAllTemplates(): Flow<List<SetTemplate>> = db.setTemplateDao().getAllTemplates()
    suspend fun insertTemplate(template: SetTemplate) = db.setTemplateDao().insert(template)
    suspend fun updateTemplate(template: SetTemplate) = db.setTemplateDao().update(template)
    suspend fun deleteTemplate(template: SetTemplate) = db.setTemplateDao().delete(template)
    suspend fun getTemplateById(id: Long) = db.setTemplateDao().getById(id)
    fun getTemplatesByClothType(clothType: String) = db.setTemplateDao().getTemplatesByClothType(clothType)

    // CreatedSet operations
    fun getAllCreatedSets(): Flow<List<CreatedSet>> = db.createdSetDao().getAllCreatedSets()
    suspend fun insertCreatedSet(cs: CreatedSet) = db.createdSetDao().insert(cs)
    suspend fun updateCreatedSet(cs: CreatedSet) = db.createdSetDao().update(cs)
    fun getCreatedSetsByBatch(batchId: Long) = db.createdSetDao().getCreatedSetsByBatch(batchId)
    suspend fun getTotalSetsCreatedForBatch(batchId: Long) = db.createdSetDao().totalSetsCreatedForBatch(batchId)
    suspend fun getTotalMetersConsumedForBatch(batchId: Long) = db.createdSetDao().getTotalMetersConsumedForBatch(batchId)
    suspend fun getCreatedSetById(id: Long) = db.createdSetDao().getById(id)

    // Processing operations
    fun getActiveProcessing(): Flow<List<ProcessingRecord>> = db.processingDao().getActiveProcessing()
    suspend fun insertProcessing(pr: ProcessingRecord) = db.processingDao().insert(pr)
    suspend fun updateProcessing(pr: ProcessingRecord) = db.processingDao().update(pr)
    fun getActiveByStage(stage: String) = db.processingDao().getActiveByStage(stage)
    fun getByCreatedSet(createdSetId: Long) = db.processingDao().getByCreatedSet(createdSetId)
    suspend fun getTotalSentForStage(csId: Long, stage: String) = db.processingDao().totalSentForStage(csId, stage)
    suspend fun getProcessingById(id: Long) = db.processingDao().getById(id)
    fun getCompletedProcessing(): Flow<List<ProcessingRecord>> = db.processingDao().getCompletedProcessing()
    fun getCompletedByWorker(workerName: String) = db.processingDao().getCompletedByWorker(workerName)

    // Loss operations
    fun getAllLosses(): Flow<List<LossRecord>> = db.lossDao().getAllLosses()
    suspend fun insertLoss(loss: LossRecord) = db.lossDao().insert(loss)
    suspend fun updateLoss(loss: LossRecord) = db.lossDao().update(loss)
    suspend fun deleteLoss(loss: LossRecord) = db.lossDao().delete(loss)
    fun getLossesByCreatedSet(createdSetId: Long) = db.lossDao().getLossesByCreatedSet(createdSetId)
    suspend fun getTotalLossSetsForCreatedSet(createdSetId: Long) = db.lossDao().getTotalLossSetsForCreatedSet(createdSetId)
    suspend fun getTotalLossMetersForCreatedSet(createdSetId: Long) = db.lossDao().getTotalLossMetersForCreatedSet(createdSetId)

    // Sales operations
    fun getAllSales(): Flow<List<Sale>> = db.salesDao().getAllSales()
    suspend fun insertSale(s: Sale) = db.salesDao().insert(s)
    suspend fun updateSale(s: Sale) = db.salesDao().update(s)
    suspend fun deleteSale(s: Sale) = db.salesDao().delete(s)
    fun getSalesByCreatedSet(createdSetId: Long) = db.salesDao().getSalesByCreatedSet(createdSetId)
    fun getSalesByStatus(status: String) = db.salesDao().getSalesByStatus(status)
    suspend fun getSaleById(id: Long) = db.salesDao().getById(id)

    // Payment operations
    fun getAllPayments(): Flow<List<Payment>> = db.paymentDao().getAllPayments()
    suspend fun insertPayment(p: Payment) = db.paymentDao().insert(p)
    suspend fun updatePayment(p: Payment) = db.paymentDao().update(p)
    suspend fun deletePayment(p: Payment) = db.paymentDao().delete(p)
    fun getPaymentsByPartyType(partyType: String) = db.paymentDao().getPaymentsByPartyType(partyType)
    fun getPaymentsByPartyName(partyName: String) = db.paymentDao().getPaymentsByPartyName(partyName)
    fun getPaymentsForWorker(workerName: String) = db.paymentDao().getPaymentsForWorker(workerName)
    suspend fun getPaymentById(id: Long) = db.paymentDao().getById(id)
    suspend fun getDistinctPartyNames(partyType: String) = db.paymentDao().getDistinctPartyNames(partyType)

    // Receipt operations
    fun getAllReceipts(): Flow<List<Receipt>> = db.receiptDao().getAllReceipts()
    suspend fun insertReceipt(r: Receipt) = db.receiptDao().insert(r)
    suspend fun updateReceipt(r: Receipt) = db.receiptDao().update(r)
    suspend fun deleteReceipt(r: Receipt) = db.receiptDao().delete(r)
    fun getReceiptsByPartyType(partyType: String) = db.receiptDao().getReceiptsByPartyType(partyType)
    fun getReceiptsByPartyName(partyName: String) = db.receiptDao().getReceiptsByPartyName(partyName)
    suspend fun getReceiptById(id: Long) = db.receiptDao().getById(id)
}
