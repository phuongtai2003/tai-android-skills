package com.example.expenses.domain

import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Locale

class MoneyTest {
    private val originalLocale = Locale.getDefault()

    @After fun tearDown() = Locale.setDefault(originalLocale)

    @Test
    fun `formats cents with a dot in any locale`() {
        for (locale in listOf(Locale.US, Locale.GERMANY, Locale("vi"))) {
            Locale.setDefault(locale)
            assertEquals("12.99", 1_299L.toPlainAmount())
        }
    }

    @Test
    fun `keeps the sign and leading zero for small negative amounts`() {
        assertEquals("-5.00", (-500L).toPlainAmount())
        assertEquals("-0.05", (-5L).toPlainAmount())
    }

    @Test
    fun `formats zero and large amounts without a thousands separator`() {
        assertEquals("0.00", 0L.toPlainAmount())
        assertEquals("1000.00", 100_000L.toPlainAmount())
    }

    @Test
    fun `puts the minus before the dollar sign in totals`() {
        assertEquals("$482.10", 48_210L.toDollarText())
        assertEquals("-$5.00", (-500L).toDollarText())
        assertEquals("$0.00", 0L.toDollarText())
    }
}
