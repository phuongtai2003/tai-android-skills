package com.example.expenses.core

import com.example.expenses.data.InMemoryExpenseRepository
import com.example.expenses.domain.ExpenseRepository

class AppContainer {
    val expenseRepository: ExpenseRepository = InMemoryExpenseRepository()
}
