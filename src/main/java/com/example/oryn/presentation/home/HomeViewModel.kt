/**
 * Projeto desenvolvido por ArrowLab - Luis Roberto
 * GitHub: PsyDucks2
 */
package com.example.oryn.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oryn.data.model.TransactionEntity
import com.example.oryn.data.repository.TransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.*
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        loadData()
    }
    
    private fun loadData() {
        viewModelScope.launch {
            combine(
                repository.getTotalIncome(),
                repository.getTotalExpense(),
                repository.getRecentTransactions()
            ) { income, expense, transactions ->
                val totalIncome = income ?: 0.0
                val totalExpense = expense ?: 0.0
                val balance = totalIncome - totalExpense
                
                HomeUiState(
                    balance = balance,
                    totalIncome = totalIncome,
                    totalExpense = totalExpense,
                    recentTransactions = transactions
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }
    
    fun deleteTransaction(transaction: TransactionEntity) {
        viewModelScope.launch {
            repository.deleteTransaction(transaction)
        }
    }
}

data class HomeUiState(
    val balance: Double = 0.0,
    val totalIncome: Double = 0.0,
    val totalExpense: Double = 0.0,
    val recentTransactions: List<TransactionEntity> = emptyList()
)
