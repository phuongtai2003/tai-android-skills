package com.example.expenses

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expenses.core.ExpensesTheme
import com.example.expenses.feature.export.ExportViewModel
import com.example.expenses.feature.list.ExpenseListRoute
import com.example.expenses.feature.list.ExpenseListViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val container = (application as ExpensesApp).container
        setContent {
            ExpensesTheme {
                ExpenseListRoute(
                    viewModel = viewModel { ExpenseListViewModel(container.expenseRepository) },
                    exportViewModel = viewModel {
                        ExportViewModel(container.expenseRepository, container.exportFileWriter, container.clock)
                    },
                )
            }
        }
    }
}
