/**
 * Projeto desenvolvido por ArrowLab - Luis Roberto
 * GitHub: PsyDucks2
 */
package com.example.oryn.presentation.reports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oryn.data.repository.TransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ReportsUiState())
    val uiState: StateFlow<ReportsUiState> = _uiState.asStateFlow()
    
    init {
        loadMonthlyData()
    }
    
    private fun loadMonthlyData() {
        viewModelScope.launch {
            val calendar = Calendar.getInstance()
            calendar.set(Calendar.DAY_OF_MONTH, 1)
            calendar.set(Calendar.HOUR_OF_DAY, 0)
            calendar.set(Calendar.MINUTE, 0)
            calendar.set(Calendar.SECOND, 0)
            val startDate = calendar.timeInMillis
            
            calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH))
            calendar.set(Calendar.HOUR_OF_DAY, 23)
            calendar.set(Calendar.MINUTE, 59)
            calendar.set(Calendar.SECOND, 59)
            val endDate = calendar.timeInMillis
            
            combine(
                repository.getTotalExpenseInPeriod(startDate, endDate),
                repository.getExpensesByCategory(startDate, endDate)
            ) { totalExpense, categoryExpenses ->
                ReportsUiState(
                    totalMonthlyExpense = totalExpense ?: 0.0,
                    expensesByCategory = categoryExpenses
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }
}

data class ReportsUiState(
    val totalMonthlyExpense: Double = 0.0,
    val expensesByCategory: Map<String, Double> = emptyMap()
)
