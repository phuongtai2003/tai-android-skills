package com.example.expenses.feature.list

import com.example.expenses.domain.Category
import com.example.expenses.domain.Expense
import com.example.expenses.domain.ExpenseId
import com.example.expenses.domain.ExpenseRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import java.time.LocalDate

@OptIn(ExperimentalCoroutinesApi::class)
class ExpenseListViewModelTest {
    private val expense = Expense(ExpenseId(1), "Tea", 300, Category.FOOD, LocalDate.of(2026, 1, 1))

    @Before fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())
    @After fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `shows content when there are expenses`() = runTest {
        assertEquals(ExpenseListUiState.Content(listOf(expense)), stateFor(flowOf(listOf(expense))))
    }

    @Test
    fun `shows empty when there are no expenses`() = runTest {
        assertEquals(ExpenseListUiState.Empty, stateFor(flowOf(emptyList())))
    }

    @Test
    fun `shows error when loading fails`() = runTest {
        assertEquals(ExpenseListUiState.Error, stateFor(flow { error("boom") }))
    }

    private suspend fun stateFor(flow: Flow<List<Expense>>) =
        ExpenseListViewModel(FakeExpenseRepository(flow)).uiState.first { it != ExpenseListUiState.Loading }

    private class FakeExpenseRepository(private val flow: Flow<List<Expense>>) : ExpenseRepository {
        override fun observeExpenses() = flow
        override suspend fun add(expense: Expense) = Unit
    }
}
