package com.example.oryn.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "installment_purchases")
data class InstallmentPurchase(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,                 // Nome da compra
    val totalAmount: Double,           // Valor total
    val installments: Int,             // Número de parcelas
    val currentInstallment: Int,       // Parcela atual
    val monthlyAmount: Double,         // Valor da parcela
    val creditCardId: Int,             // ID do cartão
    val category: String,              // Categoria
    val startDate: Long,               // Data da primeira parcela
    val isPaid: Boolean = false        // Se está quitado
)
