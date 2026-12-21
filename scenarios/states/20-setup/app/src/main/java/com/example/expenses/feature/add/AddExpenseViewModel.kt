package com.example.expenses.feature.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expenses.domain.Expense
import com.example.expenses.domain.ExpenseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface AddExpenseUiState {
    data object Editing : AddExpenseUiState
    data object Saved : AddExpenseUiState
}

class AddExpenseViewModel(private val repository: ExpenseRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<AddExpenseUiState>(AddExpenseUiState.Editing)
    val uiState: StateFlow<AddExpenseUiState> = _uiState.asStateFlow()

    fun save(expense: Expense) {
        viewModelScope.launch {
            repository.add(expense)
            _uiState.value = AddExpenseUiState.Saved
        }
    }
}
