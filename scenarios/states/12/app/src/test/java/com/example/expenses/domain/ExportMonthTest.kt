package com.example.expenses.domain

import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.LocalDate
import java.time.YearMonth

class ExportMonthTest {
    private val december = YearMonth.of(2026, 12)

    private fun expense(id: Long, date: LocalDate, cents: Long = 100) =
        Expense(ExpenseId(id), "e$id", cents, Category.OTHER, date)

    @Test
    fun `keeps the first and last day of the month and drops the days around it`() {
        val all = listOf(
            expense(1, LocalDate.of(2026, 11, 30)),
            expense(2, LocalDate.of(2026, 12, 1)),
            expense(3, LocalDate.of(2026, 12, 31)),
            expense(4, LocalDate.of(2027, 1, 1)),
        )
        assertEquals(listOf(2L, 3L), all.inMonth(december).map { it.id.value })
    }

    @Test
    fun `summary counts expenses and sums cents so refunds reduce the total`() {
        val all = (1L..11L).map { expense(it, LocalDate.of(2026, 12, 5), 1_000) } +
            expense(12, LocalDate.of(2026, 12, 6), -500)
        assertEquals(MonthSummary(december, 12, 10_500), all.summaryFor(december))
    }

    @Test
    fun `summary of a month without expenses is zero`() {
        assertEquals(MonthSummary(december, 0, 0), emptyList<Expense>().summaryFor(december))
    }
}
