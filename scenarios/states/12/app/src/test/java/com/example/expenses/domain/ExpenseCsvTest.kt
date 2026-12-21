package com.example.expenses.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate
import java.time.YearMonth

class ExpenseCsvTest {
    private fun expense(id: Long, title: String, cents: Long = 100, date: LocalDate = LocalDate.of(2026, 12, 1)) =
        Expense(ExpenseId(id), title, cents, Category.FOOD, date)

    /** Lines after the BOM and header, split on CRLF. Only valid when no title has a line break. */
    private fun rows(csv: String) = csv.removeSuffix("\r\n").split("\r\n").drop(1)

    @Test
    fun `writes BOM, header, one row per expense, no total, sorted by date`() {
        val csv = expensesToCsv(
            listOf(
                expense(2, "Train", 1_800, LocalDate.of(2026, 12, 3)),
                expense(1, "Groceries", 4_250, LocalDate.of(2026, 12, 1)),
            ),
        )
        assertEquals(
            "\uFEFFDate,Title,Category,Amount (USD)\r\n" +
                "2026-12-01,Groceries,FOOD,42.50\r\n" +
                "2026-12-03,Train,FOOD,18.00\r\n",
            csv,
        )
    }

    @Test
    fun `sorts by id when dates are equal`() {
        val csv = expensesToCsv(listOf(expense(9, "B"), expense(3, "A")))
        assertEquals(listOf("2026-12-01,A,FOOD,1.00", "2026-12-01,B,FOOD,1.00"), rows(csv))
    }

    @Test
    fun `quotes a title that contains a comma`() {
        val row = rows(expensesToCsv(listOf(expense(1, "Coffee, beans")))).single()
        assertEquals("2026-12-01,\"Coffee, beans\",FOOD,1.00", row)
    }

    @Test
    fun `doubles quotes and keeps line breaks inside one quoted cell`() {
        val csv = expensesToCsv(listOf(expense(1, "The \"big\" one"), expense(2, "two\nlines")))
        assertTrue(csv.contains("\"The \"\"big\"\" one\""))
        assertTrue(csv.contains("\"two\nlines\""))
    }

    @Test
    fun `prefixes a quote to titles that start like a formula`() {
        for (start in listOf("=1+1", "+1", "-x", "@sum")) {
            val row = rows(expensesToCsv(listOf(expense(1, start)))).single()
            assertTrue("row was $row", row.startsWith("2026-12-01,'$start,"))
        }
    }

    @Test
    fun `leaves a title with an equals sign in the middle alone`() {
        val row = rows(expensesToCsv(listOf(expense(1, "a=b")))).single()
        assertEquals("2026-12-01,a=b,FOOD,1.00", row)
    }

    @Test
    fun `guards the title but never the negative amount`() {
        val row = rows(expensesToCsv(listOf(expense(1, "-x", cents = -500)))).single()
        assertEquals("2026-12-01,'-x,FOOD,-5.00", row)
    }

    @Test
    fun `names the file after the month`() {
        assertEquals("expenses-2026-12.csv", csvFileName(YearMonth.of(2026, 12)))
    }
}
