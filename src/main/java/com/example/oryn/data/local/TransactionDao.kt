/**
 * Projeto desenvolvido por ArrowLab - Luis Roberto
 * GitHub: PsyDucks2
 */
package com.example.oryn.data.local

import androidx.room.*
import com.example.oryn.data.model.TransactionEntity
import com.example.oryn.data.model.TransactionType
import kotlinx.coroutines.flow.Flow

data class CategoryTotal(
    val category: String,
    val total: Double
)

@Dao
interface TransactionDao {
    
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<TransactionEntity>>
    
    @Query("SELECT * FROM transactions ORDER BY date DESC LIMIT 5")
    fun getRecentTransactions(): Flow<List<TransactionEntity>>
    
    @Query("SELECT * FROM transactions WHERE id = :id")
    suspend fun getTransactionById(id: Int): TransactionEntity?
    
    @Query("SELECT SUM(amount) FROM transactions WHERE type = :type")
    fun getTotalByType(type: TransactionType): Flow<Double?>
    
    @Query("""
        SELECT SUM(amount) FROM transactions 
        WHERE type = :type AND date >= :startDate AND date <= :endDate
    """)
    fun getTotalByTypeInPeriod(
        type: TransactionType, 
        startDate: Long, 
        endDate: Long
    ): Flow<Double?>
    
    @Query("""
        SELECT category, SUM(amount) as total FROM transactions 
        WHERE type = 'EXPENSE' AND date >= :startDate AND date <= :endDate
        GROUP BY category
    """)
    fun getExpensesByCategory(startDate: Long, endDate: Long): Flow<List<CategoryTotal>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: TransactionEntity)
    
    @Update
    suspend fun updateTransaction(transaction: TransactionEntity)
    
    @Delete
    suspend fun deleteTransaction(transaction: TransactionEntity)
    
    @Query("DELETE FROM transactions")
    suspend fun deleteAllTransactions()
}
