package com.example.expenses.domain

import java.time.LocalDate

@JvmInline
value class ExpenseId(val value: Long)

data class Expense(
    val id: ExpenseId,
    val title: String,
    val amountCents: Long,
    val category: Category,
    val date: LocalDate,
)

enum class Category { FOOD, TRAVEL, HOME, OTHER }
