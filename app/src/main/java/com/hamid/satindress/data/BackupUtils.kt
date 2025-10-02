package com.hamid.satindress.data

import android.content.Context
import android.os.Environment
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
// FileWriter import might not be strictly needed anymore but doesn't hurt
import java.io.FileWriter 
import java.text.SimpleDateFormat
import java.util.*

class BackupUtils(private val context: Context, private val repository: DataRepository) {

    suspend fun exportAllDataToCSV(): List<File> = withContext(Dispatchers.IO) {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val exportDir = File(context.getExternalFilesDir(null), "exports")
        exportDir.mkdirs()

        val files = mutableListOf<File>()

        // Export Cloth Batches
        repository.getAllBatches().collect { batches ->
            val file = File(exportDir, "cloth_batches_$timestamp.csv")
            file.bufferedWriter().use { writer ->
                writer.appendLine("batchId,supplierName,clothType,purchaseDate,metersPurchased,ratePerMeter,totalCost,paymentStatus")
                batches.forEach { batch ->
                    writer.appendLine("${batch.batchId},${batch.supplierName},${batch.clothType},${batch.purchaseDate},${batch.metersPurchased},${batch.ratePerMeter},${batch.totalCost},${batch.paymentStatus}")
                }
            }
            files.add(file)
        }

        // Export Set Templates
        repository.getAllTemplates().collect { templates ->
            val file = File(exportDir, "set_templates_$timestamp.csv")
            file.bufferedWriter().use { writer ->
                writer.appendLine("templateId,name,clothType,metersPerSet,partsDescription")
                templates.forEach { template ->
                    writer.appendLine("${template.templateId},${template.name},${template.clothType},${template.metersPerSet},${template.partsDescription ?: ""}")
                }
            }
            files.add(file)
        }

        // Export Created Sets
        repository.getAllCreatedSets().collect { createdSets ->
            val file = File(exportDir, "created_sets_$timestamp.csv")
            file.bufferedWriter().use { writer ->
                writer.appendLine("createdSetId,batchId,templateId,setsCreated,metersConsumed,leftoverMetersAfterCreation,createdDate")
                createdSets.forEach { set ->
                    writer.appendLine("${set.createdSetId},${set.batchId},${set.templateId},${set.setsCreated},${set.metersConsumed},${set.leftoverMetersAfterCreation},${set.createdDate}")
                }
            }
            files.add(file)
        }

        // Export Processing Records
        repository.getActiveProcessing().collect { processingRecords ->
            val file = File(exportDir, "processing_records_$timestamp.csv")
            file.bufferedWriter().use { writer ->
                writer.appendLine("processId,createdSetId,stage,qtySent,qtyReceived,workerName,startDate,endDate,cycleDays,costPerSet,totalAmount,status")
                processingRecords.forEach { record ->
                    writer.appendLine("${record.processId},${record.createdSetId},${record.stage},${record.qtySent},${record.qtyReceived},${record.workerName},${record.startDate},${record.endDate ?: ""},${record.cycleDays ?: ""},${record.costPerSet},${record.totalAmount},${record.status}")
                }
            }
            files.add(file)
        }

        // Export Loss Records
        repository.getAllLosses().collect { losses ->
            val file = File(exportDir, "loss_records_$timestamp.csv")
            file.bufferedWriter().use { writer ->
                writer.appendLine("lossId,createdSetId,lossDate,lossSets,lossMeters,reason")
                losses.forEach { loss ->
                    writer.appendLine("${loss.lossId},${loss.createdSetId},${loss.lossDate},${loss.lossSets},${loss.lossMeters},${loss.reason}")
                }
            }
            files.add(file)
        }

        // Export Sales
        repository.getAllSales().collect { sales ->
            val file = File(exportDir, "sales_$timestamp.csv")
            file.bufferedWriter().use { writer ->
                writer.appendLine("saleId,createdSetId,saleDate,customerName,qtySold,unitPrice,totalAmount,status")
                sales.forEach { sale ->
                    writer.appendLine("${sale.saleId},${sale.createdSetId},${sale.saleDate},${sale.customerName},${sale.qtySold},${sale.unitPrice},${sale.totalAmount},${sale.status}")
                }
            }
            files.add(file)
        }

        // Export Payments
        repository.getAllPayments().collect { payments ->
            val file = File(exportDir, "payments_$timestamp.csv")
            file.bufferedWriter().use { writer ->
                writer.appendLine("paymentId,partyType,partyName,referenceProcessId,amount,date,mode,notes")
                payments.forEach { payment ->
                    writer.appendLine("${payment.paymentId},${payment.partyType},${payment.partyName},${payment.referenceProcessId ?: ""},${payment.amount},${payment.date},${payment.mode},${payment.notes ?: ""}")
                }
            }
            files.add(file)
        }

        // Export Receipts
        repository.getAllReceipts().collect { receipts ->
            val file = File(exportDir, "receipts_$timestamp.csv")
            file.bufferedWriter().use { writer ->
                writer.appendLine("paymentId,partyType,partyName,referenceProcessId,amount,date,mode,notes")
                receipts.forEach { receipt ->
                    writer.appendLine("${receipt.paymentId},${receipt.partyType},${receipt.partyName},${receipt.referenceProcessId ?: ""},${receipt.amount},${receipt.date},${receipt.mode},${receipt.notes ?: ""}")
                }
            }
            files.add(file)
        }

        files
    }

    suspend fun createDatabaseBackup(): File = withContext(Dispatchers.IO) {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val backupDir = File(context.getExternalFilesDir(null), "backups")
        backupDir.mkdirs()
        
        val backupFile = File(backupDir, "satindress_db_backup_$timestamp.db")
        
        // Copy database file
        val dbFile = File(context.getDatabasePath("satindress_db").absolutePath)
        if (dbFile.exists()) {
            dbFile.copyTo(backupFile, overwrite = true)
        }
        
        backupFile
    }

    fun getGitBackupInstructions(): String {
        return """
        # Git Backup Instructions for Satindress Tracker
        
        ## Initial Setup
        1. Create a new repository on GitHub
        2. Initialize git in your project directory:
           ```bash
           git init
           git add .
           git commit -m "Initial commit"
           git branch -M main
           git remote add origin https://github.com/yourusername/satindress-tracker.git
           git push -u origin main
           ```
        
        ## Regular Backup Process
        1. Add and commit changes:
           ```bash
           git add .
           git commit -m "Update: $(date)"
           ```
        
        2. Push to GitHub:
           ```bash
           git push origin main
           ```
        
        ## .gitignore Configuration
        Add this to your .gitignore file:
        ```
        /.gradle
        /local.properties
        /.idea
        /build
        /app/build
        *.iml
        /*.keystore
        /app/src/main/assets/databases/
        /app/src/main/assets/exports/
        /app/src/main/assets/backups/
        ```
        
        ## Database Backup
        - Use the in-app export feature to create CSV backups
        - Database files are automatically excluded from git
        - Store sensitive data separately and securely
        
        ## Best Practices
        - Commit frequently with descriptive messages
        - Use branches for experimental features
        - Keep the main branch stable and deployable
        - Regular backups ensure data safety
        """.trimIndent()
    }
}

