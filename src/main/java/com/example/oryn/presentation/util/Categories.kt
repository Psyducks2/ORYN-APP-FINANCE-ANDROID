package com.example.oryn.presentation.util

object Categories {
    val EXPENSE_CATEGORIES = listOf(
        "Alimentação" to "🍔",
        "Transporte" to "🚗",
        "Lazer" to "🎮",
        "Saúde" to "⚕️",
        "Educação" to "📚",
        "Moradia" to "🏠",
        "Vestuário" to "👕",
        "Outros" to "📦"
    )
    
    val INCOME_CATEGORIES = listOf(
        "Salário" to "💼",
        "Freelance" to "💻",
        "Investimentos" to "📈",
        "Presente" to "🎁",
        "Outros" to "💰"
    )
    
    fun getCategoryEmoji(category: String): String {
        return (EXPENSE_CATEGORIES + INCOME_CATEGORIES)
            .find { it.first == category }
            ?.second ?: "📦"
    }
}
