package com.example.oryn.data.model

enum class TransactionPeriod {
    TODAY,
    WEEK,
    MONTH,
    YEAR,
    ALL;
    
    fun getDisplayName(): String = when (this) {
        TODAY -> "Hoje"
        WEEK -> "Semana"
        MONTH -> "Mês"
        YEAR -> "Ano"
        ALL -> "Tudo"
    }
}
