/**
 * Projeto desenvolvido por ArrowLab - Luis Roberto
 * GitHub: PsyDucks2
 */
package com.example.oryn.presentation.statistics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oryn.data.model.TransactionPeriod
import com.example.oryn.data.repository.TransactionRepository
import com.example.oryn.presentation.util.Categories
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject
import androidx.compose.ui.graphics.Color

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(StatisticsUiState())
    val uiState: StateFlow<StatisticsUiState> = _uiState.asStateFlow()
    
    init {
        selectPeriod(TransactionPeriod.MONTH)
    }
    
    fun selectPeriod(period: TransactionPeriod) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(selectedPeriod = period)
            loadData(period)
        }
    }
    
    private suspend fun loadData(period: TransactionPeriod) {
        val (startDate, endDate) = getPeriodRange(period)
        
        combine(
            repository.getTotalIncomeInPeriod(startDate, endDate),
            repository.getTotalExpenseInPeriod(startDate, endDate),
            repository.getAllTransactions()
        ) { income, expense, allTransactions ->
            val totalIncome = income ?: 0.0
            val totalExpense = expense ?: 0.0
            val balance = totalIncome - totalExpense
            
            // Filtrar transações do período
            val periodTransactions = allTransactions.filter { 
                it.date >= startDate && it.date <= endDate 
            }
            
            // Calcular estatísticas por categoria
            val categoryMap = periodTransactions
                .filter { it.type == com.example.oryn.data.model.TransactionType.EXPENSE }
                .groupBy { it.category }
            
            val colors = listOf(
                Color(0xFFFF6B6B), Color(0xFF4ECDC4), Color(0xFF45B7D1),
                Color(0xFFFFA07A), Color(0xFF98D8C8), Color(0xFFF7DC6F),
                Color(0xFFBB8FCE), Color(0xFF85C1E2)
            )
            
            val categoryStats = categoryMap.entries.mapIndexed { index, (category, transactions) ->
                val total = transactions.sumOf { it.amount }
                val percentage = if (totalExpense > 0) (total / totalExpense) * 100 else 0.0
                
                CategoryStat(
                    category = category,
                    emoji = Categories.getCategoryEmoji(category),
                    total = total,
                    percentage = percentage,
                    transactionCount = transactions.size,
                    color = colors[index % colors.size]
                )
            }.sortedByDescending { it.total }
            
            // Dados para gráfico de linha (últimos 7 dias)
            val dailyExpenses = calculateDailyExpenses(periodTransactions)
            
            StatisticsUiState(
                selectedPeriod = period,
                balance = balance,
                totalIncome = totalIncome,
                totalExpense = totalExpense,
                categoryStats = categoryStats,
                dailyExpenses = dailyExpenses
            )
        }.collect { state ->
            _uiState.value = state
        }
    }
    
    private fun calculateDailyExpenses(transactions: List<com.example.oryn.data.model.TransactionEntity>): List<Pair<String, Double>> {
        val calendar = Calendar.getInstance()
        val days = mutableListOf<Pair<String, Double>>()
        
        for (i in 6 downTo 0) {
            calendar.time = Date()
            calendar.add(Calendar.DAY_OF_MONTH, -i)
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            val startOfDay = calendar.timeInMillis
            
            calendar.set(Calendar.HOUR_OF_DAY, 23)
            calendar.set(Calendar.MINUTE, 59)
            calendar.set(Calendar.SECOND, 59)
            val endOfDay = calendar.timeInMillis
            
            val dayExpenses = transactions
                .filter { it.type == com.example.oryn.data.model.TransactionType.EXPENSE }
                .filter { it.date >= startOfDay && it.date <= endOfDay }
                .sumOf { it.amount }
            
            val dayName = when (i) {
                0 -> "Hoje"
                1 -> "Ontem"
                else -> ""
            }
            
            days.add(dayName to dayExpenses)
        }
        
        return days
    }
    
    private fun getPeriodRange(period: TransactionPeriod): Pair<Long, Long> {
        val calendar = Calendar.getInstance()
        val endDate = calendar.timeInMillis
        
        when (period) {
            TransactionPeriod.TODAY -> {
                calendar.set(Calendar.HOUR_OF_DAY, 0)
                calendar.set(Calendar.MINUTE, 0)
                calendar.set(Calendar.SECOND, 0)
            }
            TransactionPeriod.WEEK -> {
                calendar.add(Calendar.DAY_OF_MONTH, -7)
            }
            TransactionPeriod.MONTH -> {
                calendar.add(Calendar.MONTH, -1)
            }
            TransactionPeriod.YEAR -> {
                calendar.add(Calendar.YEAR, -1)
            }
            TransactionPeriod.ALL -> {
                return 0L to endDate
            }
        }
        
        return calendar.timeInMillis to endDate
    }
}

data class StatisticsUiState(
    val selectedPeriod: TransactionPeriod = TransactionPeriod.MONTH,
    val balance: Double = 0.0,
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val categoryStats: List<CategoryStat> = emptyList(),
    val dailyExpenses: List<Pair<String, Double>> = emptyList()
)
