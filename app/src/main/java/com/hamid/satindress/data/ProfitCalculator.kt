package com.hamid.satindress.data

import com.hamid.satindress.data.entities.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import com.hamid.satindress.data.dao.ClothBatchDao
import kotlinx.coroutines.flow.flow

class ProfitCalculator(private val repository: DataRepository) {

    data class ProfitCalculation(
        val createdSetId: Long,
        val rawCostAllocated: Double,
        val stageCostsTotal: Double,
        val totalCost: Double,
        val finishedSets: Int,
        val costPerFinishedSet: Double,
        val profitPerSet: Double,
        val profitPercentage: Double
    )

    suspend fun calculateProfitForCreatedSet(createdSetId: Long): ProfitCalculation? {
        val createdSet = repository.getCreatedSetById(createdSetId) ?: return null
        val batch = repository.getBatchById(createdSet.batchId) ?: return null

        // Raw cost allocated = metersConsumed × ratePerMeter
        val rawCostAllocated = createdSet.metersConsumed * batch.ratePerMeter

        // Stage costs total = sum of totalAmount from ProcessingRecords for this createdSetId
        val processingRecords = repository.getByCreatedSet(createdSetId)
        var stageCostsTotal = 0.0
        processingRecords.collect { records ->
            stageCostsTotal = records.sumOf { it.totalAmount }
        }

        // Total cost = Raw cost allocated + Stage costs total
        val totalCost = rawCostAllocated + stageCostsTotal

        // Finished sets = setsCreated - totalLossSets
        val totalLossSets = repository.getTotalLossSetsForCreatedSet(createdSetId)
        val finishedSets = createdSet.setsCreated - (totalLossSets ?: 0)

        // Cost per finished set = TotalCost / FinishedSets
        val costPerFinishedSet = if (finishedSets > 0) totalCost / finishedSets else 0.0

        // Get sales for this created set to calculate profit
        val sales = repository.getSalesByCreatedSet(createdSetId)
        var totalSalesAmount = 0.0
        var totalSetsSold = 0
        sales.collect { saleList ->
            totalSalesAmount = saleList.sumOf { it.totalAmount }
            totalSetsSold = saleList.sumOf { it.qtySold }
        }

        val averageSalePrice = if (totalSetsSold > 0) totalSalesAmount / totalSetsSold else 0.0
        val profitPerSet = averageSalePrice - costPerFinishedSet
        val profitPercentage = if (costPerFinishedSet > 0) (profitPerSet / costPerFinishedSet) * 100 else 0.0

        return ProfitCalculation(
            createdSetId = createdSetId,
            rawCostAllocated = rawCostAllocated,
            stageCostsTotal = stageCostsTotal,
            totalCost = totalCost,
            finishedSets = finishedSets,
            costPerFinishedSet = costPerFinishedSet,
            profitPerSet = profitPerSet,
            profitPercentage = profitPercentage
        )
    }

    fun getBatchProfitSummary(batchId: Long): Flow<BatchProfitSummary> {
        return combine(
            repository.getCreatedSetsByBatch(batchId),
            // Create a flow from the suspend function result
            flow { emit(repository.getBatchById(batchId)) }
        ) { createdSets, batch ->

            if (batch == null) return@combine BatchProfitSummary.empty()
            var totalRawCost = 0.0
            var totalStageCosts = 0.0
            var totalFinishedSets = 0
            var totalSalesAmount = 0.0

            createdSets.forEach { createdSet ->
                // Raw cost for this set
                val rawCost = createdSet.metersConsumed * ClothBatch.ratePerMeter
                totalRawCost += rawCost

                // Stage costs for this set
                repository.getByCreatedSet(createdSet.createdSetId).collect { processingRecords ->
                    totalStageCosts += processingRecords.sumOf { it.totalAmount }
                }

                // Finished sets for this set
                val lossSets = repository.getTotalLossSetsForCreatedSet(createdSet.createdSetId)
                val nonNullableLossSets = if (lossSets != null) {
                    lossSets
                } else {
                    0 // Provide a default value
                }
                totalFinishedSets += (createdSet.setsCreated - nonNullableLossSets)


                // Sales for this set
                repository.getSalesByCreatedSet(createdSet.createdSetId).collect { sales ->
                    totalSalesAmount += sales.sumOf { it.totalAmount }
                }
            }

            val totalCost = totalRawCost + totalStageCosts
            val costPerFinishedSet = if (totalFinishedSets > 0) totalCost / totalFinishedSets else 0.0
            val averageSalePrice = if (totalFinishedSets > 0) totalSalesAmount / totalFinishedSets else 0.0
            val profitPerSet = averageSalePrice - costPerFinishedSet
            val profitPercentage = if (costPerFinishedSet > 0) (profitPerSet / costPerFinishedSet) * 100 else 0.0

            BatchProfitSummary(
                batchId = batchId,
                batchName = "${batch.supplierName} - ${batch.clothType}",
                totalRawCost = totalRawCost,
                totalStageCosts = totalStageCosts,
                totalCost = totalCost,
                totalFinishedSets = totalFinishedSets,
                costPerFinishedSet = costPerFinishedSet,
                totalSalesAmount = totalSalesAmount,
                profitPerSet = profitPerSet,
                profitPercentage = profitPercentage
            )
        }
    }
}

data class BatchProfitSummary(
    val batchId: Long,
    val batchName: String,
    val totalRawCost: Double,
    val totalStageCosts: Double,
    val totalCost: Double,
    val totalFinishedSets: Int,
    val costPerFinishedSet: Double,
    val totalSalesAmount: Double,
    val profitPerSet: Double,
    val profitPercentage: Double
) {
    companion object {
        fun empty() = BatchProfitSummary(
            batchId = 0,
            batchName = "",
            totalRawCost = 0.0,
            totalStageCosts = 0.0,
            totalCost = 0.0,
            totalFinishedSets = 0,
            costPerFinishedSet = 0.0,
            totalSalesAmount = 0.0,
            profitPerSet = 0.0,
            profitPercentage = 0.0
        )
    }
}
