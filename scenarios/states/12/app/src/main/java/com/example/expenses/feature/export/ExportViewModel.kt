package com.example.expenses.feature.export

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expenses.domain.Expense
import com.example.expenses.domain.ExpenseRepository
import com.example.expenses.domain.ExportFileWriter
import com.example.expenses.domain.ExportedFile
import com.example.expenses.domain.MonthSummary
import com.example.expenses.domain.csvFileName
import com.example.expenses.domain.expensesToCsv
import com.example.expenses.domain.inMonth
import com.example.expenses.domain.summaryFor
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.IOException
import java.time.Clock
import java.time.YearMonth

sealed interface ExportUiState {
    data object Hidden : ExportUiState
    data class Loading(val month: YearMonth) : ExportUiState
    data class Empty(val month: YearMonth) : ExportUiState
    data class Content(val summary: MonthSummary, val canGoForward: Boolean, val isExporting: Boolean) : ExportUiState
    data class Error(val summary: MonthSummary, val canGoForward: Boolean) : ExportUiState
    data class ReadyToShare(val file: ExportedFile) : ExportUiState
}

class ExportViewModel(
    private val repository: ExpenseRepository,
    private val writer: ExportFileWriter,
    private val clock: Clock,
) : ViewModel() {

    private sealed interface Phase {
        data object Idle : Phase
        data object Exporting : Phase
        data object Failed : Phase
        data class Ready(val file: ExportedFile) : Phase
    }

    private data class Session(val visible: Boolean, val month: YearMonth, val phase: Phase)

    private sealed interface Expenses {
        data object Loading : Expenses
        data object LoadFailed : Expenses
        data class Loaded(val list: List<Expense>) : Expenses
    }

    private val session = MutableStateFlow(Session(visible = false, month = currentMonth(), phase = Phase.Idle))
    private var exportJob: Job? = null

    private val expenses: Flow<Expenses> = repository.observeExpenses()
        .map<List<Expense>, Expenses> { Expenses.Loaded(it) }
        .catch { emit(Expenses.LoadFailed) }
        .onStart { emit(Expenses.Loading) }

    val uiState: StateFlow<ExportUiState> = combine(session, expenses, ::toUiState)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ExportUiState.Hidden)

    fun onOpen() {
        session.value = Session(visible = true, month = currentMonth(), phase = Phase.Idle)
    }

    fun onDismiss() {
        // A finished export is already on its way to the share sheet; the screen ends it with onShareHandled().
        if (session.value.phase is Phase.Ready) return
        exportJob?.cancel()
        session.value = session.value.copy(visible = false, phase = Phase.Idle)
    }

    fun onPreviousMonth() {
        if (isBusy()) return
        session.update { it.copy(month = it.month.minusMonths(1), phase = Phase.Idle) }
    }

    fun onNextMonth() {
        if (isBusy()) return
        session.update {
            if (it.month >= currentMonth()) it else it.copy(month = it.month.plusMonths(1), phase = Phase.Idle)
        }
    }

    /** Also used by Retry. */
    fun onExport() {
        val current = session.value
        if (!current.visible || isBusy()) return
        session.value = current.copy(phase = Phase.Exporting)
        exportJob = viewModelScope.launch {
            val month = current.month
            val inMonth = repository.observeExpenses().first().inMonth(month)
            if (inMonth.isEmpty()) {
                finishExport(month, Phase.Idle)
                return@launch
            }
            val phase = try {
                Phase.Ready(writer.write(csvFileName(month), expensesToCsv(inMonth)))
            } catch (e: IOException) {
                Phase.Failed
            }
            finishExport(month, phase)
        }
    }

    fun onShareHandled() {
        session.update { it.copy(visible = false, phase = Phase.Idle) }
    }

    private fun finishExport(month: YearMonth, phase: Phase) {
        session.update { if (it.month == month) it.copy(phase = phase) else it }
    }

    private fun isBusy() = session.value.phase.let { it is Phase.Exporting || it is Phase.Ready }

    private fun currentMonth() = YearMonth.now(clock)

    private fun toUiState(session: Session, expenses: Expenses): ExportUiState {
        if (!session.visible) return ExportUiState.Hidden
        val phase = session.phase
        if (phase is Phase.Ready) return ExportUiState.ReadyToShare(phase.file)
        val canGoForward = session.month < currentMonth()
        return when (expenses) {
            Expenses.Loading -> ExportUiState.Loading(session.month)
            Expenses.LoadFailed -> ExportUiState.Error(MonthSummary(session.month, 0, 0), canGoForward)
            is Expenses.Loaded -> {
                val summary = expenses.list.summaryFor(session.month)
                when {
                    phase is Phase.Failed -> ExportUiState.Error(summary, canGoForward)
                    summary.count == 0 -> ExportUiState.Empty(session.month)
                    else -> ExportUiState.Content(summary, canGoForward, isExporting = phase is Phase.Exporting)
                }
            }
        }
    }
}
