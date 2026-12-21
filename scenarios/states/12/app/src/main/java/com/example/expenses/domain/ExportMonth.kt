package com.example.expenses.domain

import java.time.YearMonth

data class MonthSummary(val month: YearMonth, val count: Int, val totalCents: Long)

fun List<Expense>.inMonth(month: YearMonth): List<Expense> = filter { YearMonth.from(it.date) == month }

fun List<Expense>.summaryFor(month: YearMonth): MonthSummary {
    val inMonth = inMonth(month)
    return MonthSummary(month, inMonth.size, inMonth.sumOf { it.amountCents })
}
