package com.example.expenses.data

import com.example.expenses.domain.Category
import com.example.expenses.domain.Expense
import com.example.expenses.domain.ExpenseId
import com.example.expenses.domain.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate

class InMemoryExpenseRepository : ExpenseRepository {
    private val expenses = MutableStateFlow(
        listOf(
            Expense(ExpenseId(1), "Groceries", 4_250, Category.FOOD, LocalDate.of(2026, 12, 1)),
            Expense(ExpenseId(2), "Train ticket", 1_800, Category.TRAVEL, LocalDate.of(2026, 12, 3)),
            Expense(ExpenseId(3), "Coffee, beans", 1_299, Category.FOOD, LocalDate.of(2026, 11, 20)),
        ),
    )

    override fun observeExpenses(): Flow<List<Expense>> = expenses
    override suspend fun add(expense: Expense) = expenses.update { it + expense }
}
