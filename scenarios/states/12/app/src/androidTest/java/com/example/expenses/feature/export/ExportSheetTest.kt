package com.example.expenses.feature.export

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.assertIsDisplayed
import com.example.expenses.core.ExpensesTheme
import com.example.expenses.domain.MonthSummary
import org.junit.Rule
import org.junit.Test
import java.time.YearMonth

@OptIn(ExperimentalMaterial3Api::class)
// Test names are camelCase sentences: backticked names with spaces do not dex for minSdk below 30.
class ExportSheetTest {
    @get:Rule val rule = createComposeRule()

    private val december = YearMonth.of(2026, 12)
    private val callbacks = ExportSheetCallbacks({}, {}, {}, {})

    private fun show(state: ExportUiState) {
        rule.setContent { ExpensesTheme { ExportSheet(state, callbacks) } }
    }

    @Test
    fun contentShowsTheTotalTheCountAndAnEnabledExportButton() {
        show(ExportUiState.Content(MonthSummary(december, 12, 48_210), canGoForward = true, isExporting = false))

        rule.onNodeWithTag("export_total").assertTextEquals("$482.10")
        rule.onNodeWithTag("export_count").assertTextEquals("12 expenses")
        rule.onNodeWithTag("export_button").assertIsEnabled()
    }

    @Test
    fun aNegativeTotalPutsTheMinusBeforeTheDollarSign() {
        show(ExportUiState.Content(MonthSummary(december, 1, -500), canGoForward = true, isExporting = false))

        rule.onNodeWithTag("export_total").assertTextEquals("-$5.00")
        rule.onNodeWithTag("export_count").assertTextEquals("1 expense")
    }

    @Test
    fun emptyShowsTheNoteAndADisabledExportButton() {
        show(ExportUiState.Empty(YearMonth.of(2026, 11)))

        rule.onNodeWithTag("export_empty").assertIsDisplayed()
        rule.onNodeWithTag("export_button").assertIsNotEnabled()
    }

    @Test
    fun errorShowsTheMessageAndARetryButton() {
        show(ExportUiState.Error(MonthSummary(december, 12, 48_210), canGoForward = true))

        rule.onNodeWithTag("export_error").assertIsDisplayed()
        rule.onNodeWithTag("export_button").assertTextEquals("Retry").assertIsEnabled()
    }

    @Test
    fun nextArrowIsDisabledWhenTheMonthCannotGoForward() {
        show(ExportUiState.Content(MonthSummary(december, 2, 100), canGoForward = false, isExporting = false))

        rule.onNodeWithTag("export_next").assertIsNotEnabled()
        rule.onNodeWithTag("export_previous").assertIsEnabled()
    }

    @Test
    fun exportingShowsASpinnerAndTheButtonCannotBeClicked() {
        show(ExportUiState.Content(MonthSummary(december, 2, 100), canGoForward = true, isExporting = true))

        rule.onNodeWithTag("export_spinner").assertIsDisplayed()
        rule.onNodeWithTag("export_button").assertIsNotEnabled()
        rule.onNodeWithTag("export_previous").assertIsNotEnabled()
    }
}
