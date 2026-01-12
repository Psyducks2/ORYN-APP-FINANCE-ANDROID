package com.example.oryn.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "credit_cards")
data class CreditCard(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,              // Ex: "Nubank", "Inter"
    val lastFourDigits: String,    // Últimos 4 dígitos
    val color: String,             // Cor do cartão em hex
    val limit: Double,             // Limite total
    val closingDay: Int,           // Dia de fechamento
    val dueDay: Int                // Dia de vencimento
)
