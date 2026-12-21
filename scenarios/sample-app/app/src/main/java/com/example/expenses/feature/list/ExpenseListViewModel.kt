package com.example.expenses.feature.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expenses.domain.Expense
import com.example.expenses.domain.ExpenseRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

sealed interface ExpenseListUiState {
    data object Loading : ExpenseListUiState
    data object Empty : ExpenseListUiState
    data object Error : ExpenseListUiState
    data class Content(val expenses: List<Expense>) : ExpenseListUiState
}

class ExpenseListViewModel(repository: ExpenseRepository) : ViewModel() {
    val uiState: StateFlow<ExpenseListUiState> = repository.observeExpenses()
        .map { if (it.isEmpty()) ExpenseListUiState.Empty else ExpenseListUiState.Content(it) }
        .catch { emit(ExpenseListUiState.Error) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ExpenseListUiState.Loading)
}
