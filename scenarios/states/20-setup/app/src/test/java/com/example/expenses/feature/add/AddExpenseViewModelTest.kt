package com.example.expenses.feature.add

import app.cash.turbine.test
import com.example.expenses.domain.Category
import com.example.expenses.domain.Expense
import com.example.expenses.domain.ExpenseId
import com.example.expenses.domain.ExpenseRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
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
class AddExpenseViewModelTest {
    private val expense = Expense(ExpenseId(1), "Tea", 300, Category.FOOD, LocalDate.of(2026, 1, 1))

    @Before fun setUp() = Dispatchers.setMain(UnconfinedTestDispatcher())
    @After fun tearDown() = Dispatchers.resetMain()

    @Test
    fun `moves from editing to saved after saving`() = runTest {
        val repository = FakeExpenseRepository()
        val viewModel = AddExpenseViewModel(repository)

        viewModel.uiState.test {
            assertEquals(AddExpenseUiState.Editing, awaitItem())
            viewModel.save(expense)
            assertEquals(AddExpenseUiState.Saved, awaitItem())
        }
        assertEquals(listOf(expense), repository.added)
    }

    private class FakeExpenseRepository : ExpenseRepository {
        val added = mutableListOf<Expense>()
        override fun observeExpenses() = flowOf(added.toList())
        override suspend fun add(expense: Expense) { added += expense }
    }
}
