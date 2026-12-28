package com.example.expenses.domain

/** Turns cents into text like `1,299.00`. Integer maths only, so the locale never matters. */
fun Long.toPlainAmount(): String {
    val negative = this < 0
    // Work on the negative side so Long.MIN_VALUE does not overflow.
    val absWhole = if (negative) -(this / 100) else this / 100
    val absCents = if (negative) -(this % 100) else this % 100
    val sign = if (negative) "-" else ""
    val grouped = absWhole.toString().reversed().chunked(3).joinToString(",").reversed()
    return "$sign$grouped.${absCents.toString().padStart(2, '0')}"
}

/** Total shown on screen: `$482.10`, or `-$5.00` when negative. */
fun Long.toDollarText(): String =
    if (this < 0) "-$" + toPlainAmount().removePrefix("-") else "$" + toPlainAmount()
