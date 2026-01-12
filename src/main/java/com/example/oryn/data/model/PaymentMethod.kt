package com.example.oryn.data.model

enum class PaymentMethod {
    CASH,           // Dinheiro
    DEBIT_CARD,     // Cartão de Débito
    CREDIT_CARD,    // Cartão de Crédito
    PIX,            // PIX
    BANK_TRANSFER;  // Transferência Bancária
    
    fun getDisplayName(): String = when (this) {
        CASH -> "Dinheiro"
        DEBIT_CARD -> "Cartão de Débito"
        CREDIT_CARD -> "Cartão de Crédito"
        PIX -> "PIX"
        BANK_TRANSFER -> "Transferência Bancária"
    }
    
    fun getEmoji(): String = when (this) {
        CASH -> "💵"
        DEBIT_CARD -> "💳"
        CREDIT_CARD -> "💳"
        PIX -> "📱"
        BANK_TRANSFER -> "🏦"
    }
}
