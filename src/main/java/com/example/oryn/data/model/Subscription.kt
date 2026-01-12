package com.example.oryn.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "subscriptions")
data class Subscription(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,                  // Ex: "Netflix", "Spotify"
    val amount: Double,                // Valor mensal
    val billingDay: Int,               // Dia da cobrança
    val category: String,              // Categoria
    val paymentMethod: PaymentMethod,  // Forma de pagamento
    val creditCardId: Int? = null,     // ID do cartão (se for cartão)
    val isActive: Boolean = true,      // Se está ativa
    val startDate: Long,               // Data de início
    val iconEmoji: String = "📺"       // Emoji personalizado
)
