package com.example.expenses.core

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.expenses.ExpensesApp
import com.example.expenses.domain.Category
import com.example.expenses.domain.Expense
import com.example.expenses.domain.ExpenseId
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.time.LocalDate

/** Adds an expense when the quick-add widget sends one. */
class AddExpenseReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val container = (context.applicationContext as ExpensesApp).container
        val expense = Expense(
            id = ExpenseId(System.currentTimeMillis()),
            title = intent.getStringExtra("title").orEmpty(),
            amountCents = intent.getLongExtra("amountCents", 0),
            category = Category.valueOf(intent.getStringExtra("category") ?: "OTHER"),
            date = LocalDate.now(container.clock),
        )
        val pending = goAsync()
        CoroutineScope(Dispatchers.Default).launch {
            container.expenseRepository.add(expense)
            pending.finish()
        }
    }
}
