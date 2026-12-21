package com.example.expenses.feature.add

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expenses.domain.Expense
import com.example.expenses.domain.ExpenseRepository
import kotlinx.coroutines.launch

class AddExpenseViewModel(private val repository: ExpenseRepository) : ViewModel() {
    private val _saved = MutableLiveData(false)
    val saved: LiveData<Boolean> = _saved

    fun save(expense: Expense) {
        viewModelScope.launch {
            repository.add(expense)
            _saved.value = true
        }
    }
}
