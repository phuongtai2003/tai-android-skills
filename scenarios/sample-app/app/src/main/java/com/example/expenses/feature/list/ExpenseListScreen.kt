package com.example.expenses.feature.list

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.expenses.R

@Composable
fun ExpenseListRoute(viewModel: ExpenseListViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    ExpenseListScreen(state)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseListScreen(state: ExpenseListUiState) {
    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(R.string.list_title)) }) }) { padding ->
        val modifier = Modifier.padding(padding)
        when (state) {
            ExpenseListUiState.Loading -> CircularProgressIndicator(modifier.testTag("list_loading"))
            ExpenseListUiState.Empty -> Text(stringResource(R.string.list_empty), modifier.testTag("list_empty"))
            ExpenseListUiState.Error -> Text(stringResource(R.string.list_error), modifier.testTag("list_error"))
            is ExpenseListUiState.Content -> LazyColumn(modifier.testTag("list_content")) {
                items(state.expenses, key = { it.id.value }) { expense ->
                    ListItem(
                        headlineContent = { Text(expense.title) },
                        supportingContent = { Text("${expense.category} · ${expense.date}") },
                        trailingContent = { Text("%.2f".format(expense.amountCents / 100.0)) },
                    )
                }
            }
        }
    }
}
