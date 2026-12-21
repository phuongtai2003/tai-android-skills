package com.example.expenses.feature.export

import com.example.expenses.domain.Category
import com.example.expenses.domain.Expense
import com.example.expenses.domain.ExpenseId
import com.example.expenses.domain.ExpenseRepository
import com.example.expenses.domain.ExportFileWriter
import com.example.expenses.domain.ExportedFile
import com.example.expenses.domain.MonthSummary
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.io.File
import java.io.IOException
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.YearMonth
import java.time.ZoneOffset

@OptIn(ExperimentalCoroutinesApi::class)
class ExportViewModelTest {
    private val clock = Clock.fixed(Instant.parse("2026-12-21T10:00:00Z"), ZoneOffset.UTC)
    private val december = YearMonth.of(2026, 12)
    private val november = YearMonth.of(2026, 11)

    private fun expense(id: Long, date: LocalDate, cents: Long = 1_000) =
        Expense(ExpenseId(id), "e$id", cents, Category.FOOD, date)

    private val decemberExpenses = listOf(
        expense(1, LocalDate.of(2026, 12, 1)),
        expense(2, LocalDate.of(2026, 12, 3), 500),
    )

    private val repository = FakeRepository(decemberExpenses)
    private val writer = FakeWriter()

    @Before fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())
    @After fun tearDown() = Dispatchers.resetMain()

    private fun TestScope.viewModel(): ExportViewModel {
        val vm = ExportViewModel(repository, writer, clock)
        // WhileSubscribed only runs while someone collects, like the sheet does.
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { vm.uiState.collect {} }
        return vm
    }

    @Test
    fun `exports the open month and ends ready to share`() = runTest {
        val vm = viewModel()
        vm.onOpen()
        assertEquals(ExportUiState.Content(MonthSummary(december, 2, 1_500), canGoForward = false, isExporting = false), vm.uiState.value)

        vm.onExport()

        assertEquals(listOf("expenses-2026-12.csv"), writer.names)
        assertEquals(ExportUiState.ReadyToShare(writer.result), vm.uiState.value)
        assertTrue(writer.contents.single().startsWith("\uFEFFDate,Title,Category,Amount (USD)"))
    }

    @Test
    fun `shows empty straight away for a month without expenses and does not write`() = runTest {
        val vm = viewModel()
        vm.onOpen()
        vm.onPreviousMonth()

        assertEquals(ExportUiState.Empty(november), vm.uiState.value)
        vm.onExport()
        assertEquals(emptyList<String>(), writer.names)
        assertEquals(ExportUiState.Empty(november), vm.uiState.value)
    }

    @Test
    fun `shows error when writing fails and succeeds on retry`() = runTest {
        val vm = viewModel()
        vm.onOpen()
        writer.failure = IOException("disk full")

        vm.onExport()
        assertEquals(ExportUiState.Error(MonthSummary(december, 2, 1_500), canGoForward = false), vm.uiState.value)

        writer.failure = null
        vm.onExport()
        assertEquals(ExportUiState.ReadyToShare(writer.result), vm.uiState.value)
    }

    @Test
    fun `ignores a second export while the first is running`() = runTest {
        val vm = viewModel()
        vm.onOpen()
        writer.gate = CompletableDeferred()

        vm.onExport()
        vm.onExport()

        assertEquals(1, writer.names.size)
        assertTrue((vm.uiState.value as ExportUiState.Content).isExporting)
    }

    @Test
    fun `cannot go past the current month and can go back one month`() = runTest {
        val vm = viewModel()
        vm.onOpen()

        vm.onNextMonth()
        assertEquals(december, (vm.uiState.value as ExportUiState.Content).summary.month)
        assertEquals(false, (vm.uiState.value as ExportUiState.Content).canGoForward)

        vm.onPreviousMonth()
        assertEquals(ExportUiState.Empty(november), vm.uiState.value)
        vm.onNextMonth()
        assertEquals(december, (vm.uiState.value as ExportUiState.Content).summary.month)
    }

    @Test
    fun `ignores month changes while exporting`() = runTest {
        val vm = viewModel()
        vm.onOpen()
        writer.gate = CompletableDeferred()
        vm.onExport()

        vm.onPreviousMonth()

        assertEquals(december, (vm.uiState.value as ExportUiState.Content).summary.month)
    }

    @Test
    fun `a new collector during an export sees one ready state, then hidden after it is handled`() = runTest {
        val vm = viewModel()
        vm.onOpen()
        writer.gate = CompletableDeferred()
        vm.onExport()

        // Like a rotation: a second collector joins while the export is still running.
        val seen = mutableListOf<ExportUiState>()
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) { vm.uiState.collect { seen += it } }
        writer.gate!!.complete(Unit)

        assertEquals(1, seen.count { it is ExportUiState.ReadyToShare })
        vm.onShareHandled()
        assertEquals(ExportUiState.Hidden, vm.uiState.value)
        assertEquals(1, seen.count { it is ExportUiState.ReadyToShare })
    }

    @Test
    fun `dismissing during an export cancels it and shares nothing`() = runTest {
        val vm = viewModel()
        vm.onOpen()
        writer.gate = CompletableDeferred()
        vm.onExport()

        vm.onDismiss()

        assertEquals(ExportUiState.Hidden, vm.uiState.value)
        assertTrue(writer.cancelled)
        assertEquals(1, writer.names.size)
    }

    @Test
    fun `updates count and total when expenses change while open`() = runTest {
        val vm = viewModel()
        vm.onOpen()

        repository.flow.value = decemberExpenses + expense(3, LocalDate.of(2026, 12, 9), -200)

        assertEquals(MonthSummary(december, 3, 1_300), (vm.uiState.value as ExportUiState.Content).summary)
    }

    private class FakeRepository(initial: List<Expense>) : ExpenseRepository {
        val flow = MutableStateFlow(initial)
        override fun observeExpenses() = flow
        override suspend fun add(expense: Expense) = Unit
    }

    private class FakeWriter : ExportFileWriter {
        val names = mutableListOf<String>()
        val contents = mutableListOf<String>()
        val result = ExportedFile(File("expenses-2026-12.csv"))
        var failure: IOException? = null
        var gate: CompletableDeferred<Unit>? = null
        var cancelled = false

        override suspend fun write(fileName: String, content: String): ExportedFile {
            names += fileName
            contents += content
            try {
                gate?.await()
            } catch (e: kotlinx.coroutines.CancellationException) {
                cancelled = true
                throw e
            }
            failure?.let { throw it }
            return result
        }
    }
}
