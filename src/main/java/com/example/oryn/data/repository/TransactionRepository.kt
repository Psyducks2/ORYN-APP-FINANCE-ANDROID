/**
 * Projeto desenvolvido por ArrowLab - Luis Roberto
 * GitHub: PsyDucks2
 */
package com.example.oryn.data.repository

import com.example.oryn.data.local.TransactionDao
import com.example.oryn.data.model.TransactionEntity
import com.example.oryn.data.model.TransactionType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepository @Inject constructor(
    private val transactionDao: TransactionDao
) {
    
    fun getAllTransactions(): Flow<List<TransactionEntity>> = 
        transactionDao.getAllTransactions()
    
    fun getRecentTransactions(): Flow<List<TransactionEntity>> = 
        transactionDao.getRecentTransactions()
    
    suspend fun getTransactionById(id: Int): TransactionEntity? = 
        transactionDao.getTransactionById(id)
    
    fun getTotalIncome(): Flow<Double?> = 
        transactionDao.getTotalByType(TransactionType.INCOME)
    
    fun getTotalExpense(): Flow<Double?> = 
        transactionDao.getTotalByType(TransactionType.EXPENSE)
    
    fun getTotalIncomeInPeriod(startDate: Long, endDate: Long): Flow<Double?> = 
        transactionDao.getTotalByTypeInPeriod(TransactionType.INCOME, startDate, endDate)
    
    fun getTotalExpenseInPeriod(startDate: Long, endDate: Long): Flow<Double?> = 
        transactionDao.getTotalByTypeInPeriod(TransactionType.EXPENSE, startDate, endDate)
    
    fun getExpensesByCategory(startDate: Long, endDate: Long): Flow<Map<String, Double>> = 
        transactionDao.getExpensesByCategory(startDate, endDate).map { list ->
            list.associate { it.category to it.total }
        }
    
    suspend fun insertTransaction(transaction: TransactionEntity) = 
        transactionDao.insertTransaction(transaction)
    
    suspend fun updateTransaction(transaction: TransactionEntity) = 
        transactionDao.updateTransaction(transaction)
    
    suspend fun deleteTransaction(transaction: TransactionEntity) = 
        transactionDao.deleteTransaction(transaction)
    
    suspend fun deleteAllTransactions() = 
        transactionDao.deleteAllTransactions()
}
