package com.example.expenses.domain

/** Turns cents into plain text like `12.99`. Integer maths only, so the locale never matters. */
fun Long.toPlainAmount(): String {
    val negative = this < 0
    // Work on the negative side so Long.MIN_VALUE does not overflow.
    val absWhole = if (negative) -(this / 100) else this / 100
    val absCents = if (negative) -(this % 100) else this % 100
    val sign = if (negative) "-" else ""
    return "$sign$absWhole.${absCents.toString().padStart(2, '0')}"
}

/** Total shown on screen: `$482.10`, or `-$5.00` when negative. */
fun Long.toDollarText(): String =
    if (this < 0) "-$" + toPlainAmount().removePrefix("-") else "$" + toPlainAmount()
