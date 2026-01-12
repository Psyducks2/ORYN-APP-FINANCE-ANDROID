/**
 * Projeto desenvolvido por ArrowLab - Luis Roberto
 * GitHub: PsyDucks2
 */
package com.example.oryn.presentation.add_transaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.oryn.data.model.TransactionEntity
import com.example.oryn.data.model.TransactionType
import com.example.oryn.data.repository.TransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddTransactionViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(AddTransactionUiState())
    val uiState: StateFlow<AddTransactionUiState> = _uiState.asStateFlow()
    
    fun onTitleChange(title: String) {
        _uiState.value = _uiState.value.copy(title = title)
    }
    
    fun onAmountChange(amount: String) {
        _uiState.value = _uiState.value.copy(amount = amount)
    }
    
    fun onTypeChange(type: TransactionType) {
        _uiState.value = _uiState.value.copy(type = type)
    }
    
    fun onCategoryChange(category: String) {
        _uiState.value = _uiState.value.copy(category = category)
    }
    
    fun onDateChange(date: Long) {
        _uiState.value = _uiState.value.copy(date = date)
    }
    
    fun saveTransaction(onSuccess: () -> Unit) {
        val state = _uiState.value
        
        if (state.title.isBlank()) {
            _uiState.value = state.copy(error = "O título não pode estar vazio")
            return
        }
        
        val amountValue = state.amount.toDoubleOrNull()
        if (amountValue == null || amountValue <= 0) {
            _uiState.value = state.copy(error = "Digite um valor válido")
            return
        }
        
        if (state.category.isBlank()) {
            _uiState.value = state.copy(error = "Selecione uma categoria")
            return
        }
        
        viewModelScope.launch {
            val transaction = TransactionEntity(
                title = state.title,
                amount = amountValue,
                type = state.type,
                category = state.category,
                date = state.date
            )
            repository.insertTransaction(transaction)
            onSuccess()
        }
    }
    
    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class AddTransactionUiState(
    val title: String = "",
    val amount: String = "",
    val type: TransactionType = TransactionType.EXPENSE,
    val category: String = "",
    val date: Long = System.currentTimeMillis(),
    val error: String? = null
)
