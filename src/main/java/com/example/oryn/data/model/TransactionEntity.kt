/**
 * Projeto desenvolvido por ArrowLab - Luis Roberto
 * GitHub: PsyDucks2
 */
package com.example.oryn.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) 
    val id: Int = 0,
    val title: String,
    val amount: Double,
    val type: TransactionType,
    val category: String,
    val date: Long // Timestamp
)

enum class TransactionType {
    INCOME,  // Receita
    EXPENSE  // Despesa
}
