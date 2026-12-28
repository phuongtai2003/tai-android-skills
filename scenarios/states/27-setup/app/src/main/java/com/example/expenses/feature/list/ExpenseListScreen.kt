package com.example.expenses.feature.list

import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.expenses.R
import com.example.expenses.core.shareExport
import com.example.expenses.domain.toPlainAmount
import com.example.expenses.feature.export.ExportSheet
import com.example.expenses.feature.export.ExportSheetCallbacks
import com.example.expenses.feature.export.ExportUiState
import com.example.expenses.feature.export.ExportViewModel
import java.time.YearMonth

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseListRoute(viewModel: ExpenseListViewModel, exportViewModel: ExportViewModel) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val exportState by exportViewModel.uiState.collectAsStateWithLifecycle()
    val activity = LocalActivity.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    // The share state has no month or total, so the sheet keeps showing the last real state while it slides down.
    var lastSheetState by remember { mutableStateOf<ExportUiState?>(null) }
    if (exportState !is ExportUiState.Hidden && exportState !is ExportUiState.ReadyToShare) {
        lastSheetState = exportState
    }
    if (exportState is ExportUiState.Hidden) lastSheetState = null

    ExpenseListScreen(state, onExportClick = exportViewModel::onOpen)

    if (exportState !is ExportUiState.Hidden) {
        ExportSheet(
            state = lastSheetState ?: ExportUiState.Loading(YearMonth.now()),
            callbacks = ExportSheetCallbacks(
                onDismiss = exportViewModel::onDismiss,
                onPreviousMonth = exportViewModel::onPreviousMonth,
                onNextMonth = exportViewModel::onNextMonth,
                onExport = exportViewModel::onExport,
            ),
            sheetState = sheetState,
        )
    }

    (exportState as? ExportUiState.ReadyToShare)?.let { ready ->
        LaunchedEffect(ready) {
            // Close the sheet first, so the share sheet does not open on top of it.
            sheetState.hide()
            activity?.let { shareExport(it, ready.file) }
            exportViewModel.onShareHandled()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseListScreen(state: ExpenseListUiState, onExportClick: () -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.list_title)) },
                actions = {
                    IconButton(onClick = onExportClick, modifier = Modifier.testTag("list_export")) {
                        Icon(painterResource(R.drawable.ic_export), stringResource(R.string.export_action))
                    }
                },
            )
        },
    ) { padding ->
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
                        trailingContent = { Text(expense.amountCents.toPlainAmount()) },
                    )
                }
            }
        }
    }
}
