package com.example.expenses.domain

import java.time.YearMonth

private const val BOM = "\uFEFF"
private const val HEADER = "Date,Title,Category,Amount (USD)"
private const val LINE_END = "\r\n"
private val FORMULA_STARTS = setOf('=', '+', '-', '@', '\t', '\r')

/** CSV for Excel: UTF-8 BOM first, CRLF line ends, rows sorted by date then id. */
fun expensesToCsv(expenses: List<Expense>): String {
    val rows = expenses.sortedWith(compareBy({ it.date }, { it.id.value }))
    return buildString {
        append(BOM).append(HEADER).append(LINE_END)
        for (e in rows) {
            append(e.date).append(',')
                .append(cell(guardFormula(e.title))).append(',')
                .append(e.category.name).append(',')
                .append(e.amountCents.toPlainAmount())
                .append(LINE_END)
        }
    }
}

fun csvFileName(month: YearMonth): String = "expenses-$month.csv"

// Only titles go through this. The amount column stays a plain number.
private fun guardFormula(text: String): String =
    if (text.isNotEmpty() && text.first() in FORMULA_STARTS) "'$text" else text

private fun cell(text: String): String =
    if (text.any { it == ',' || it == '"' || it == '\n' || it == '\r' }) {
        "\"" + text.replace("\"", "\"\"") + "\""
    } else {
        text
    }
