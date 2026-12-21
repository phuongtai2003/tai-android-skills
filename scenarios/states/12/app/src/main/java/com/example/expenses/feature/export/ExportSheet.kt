package com.example.expenses.feature.export

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SheetState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.paneTitle
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.expenses.R
import com.example.expenses.domain.toDollarText
import java.time.YearMonth
import java.time.format.DateTimeFormatter

class ExportSheetCallbacks(
    val onDismiss: () -> Unit,
    val onPreviousMonth: () -> Unit,
    val onNextMonth: () -> Unit,
    val onExport: () -> Unit,
)

private val GroupSpace = 24.dp
private val FadeSpec = tween<Float>(durationMillis = 200)

/** Month picker sheet. [state] must not be Hidden or ReadyToShare; the route keeps showing the last real state. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExportSheet(
    state: ExportUiState,
    callbacks: ExportSheetCallbacks,
    sheetState: SheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
) {
    val sheetTitle = stringResource(R.string.export_sheet_title)
    ModalBottomSheet(
        onDismissRequest = callbacks.onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
        modifier = Modifier.testTag("export_sheet").semantics { paneTitle = sheetTitle },
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = GroupSpace)
                .padding(bottom = GroupSpace),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(GroupSpace),
        ) {
            SheetBody(state, callbacks)
        }
    }
}

@Composable
private fun SheetBody(state: ExportUiState, callbacks: ExportSheetCallbacks) {
    val month = state.monthOrNull() ?: return
    val canGoBack = state !is ExportUiState.Content || !state.isExporting
    val canGoForward = when (state) {
        is ExportUiState.Content -> state.canGoForward && !state.isExporting
        is ExportUiState.Error -> state.canGoForward
        else -> month < YearMonth.now()
    }
    MonthSwitcher(month, canGoBack, canGoForward, callbacks)

    // Month, total and count are read as one group by screen readers.
    Column(
        modifier = Modifier.semantics(mergeDescendants = true) {},
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val totalCents = when (state) {
            is ExportUiState.Content -> state.summary.totalCents
            is ExportUiState.Error -> state.summary.totalCents
            is ExportUiState.Empty -> 0L
            else -> null
        }
        Crossfade(targetState = totalCents, animationSpec = FadeSpec, label = "total") { cents ->
            Text(
                text = cents?.toDollarText().orEmpty(),
                style = MaterialTheme.typography.displaySmall,
                maxLines = 1,
                modifier = Modifier.testTag("export_total"),
            )
        }
        val count = when (state) {
            is ExportUiState.Content -> state.summary.count
            is ExportUiState.Error -> state.summary.count
            else -> null
        }
        if (count != null) {
            Text(
                text = pluralStringResource(R.plurals.export_count, count, count),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.testTag("export_count"),
            )
        }
    }

    AnimatedVisibility(visible = state is ExportUiState.Empty, enter = fadeIn(FadeSpec), exit = fadeOut(FadeSpec)) {
        Text(
            text = stringResource(R.string.export_empty, month.label()),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }.testTag("export_empty"),
        )
    }
    AnimatedVisibility(visible = state is ExportUiState.Error, enter = fadeIn(FadeSpec), exit = fadeOut(FadeSpec)) {
        ErrorBox()
    }

    val isExporting = state is ExportUiState.Content && state.isExporting
    val isError = state is ExportUiState.Error
    Button(
        onClick = callbacks.onExport,
        enabled = state is ExportUiState.Content && !isExporting || isError,
        colors = ButtonDefaults.buttonColors(
            // While exporting the button is not clickable, but it keeps its colour so the spinner stays calm.
            disabledContainerColor = if (isExporting) MaterialTheme.colorScheme.primary else ButtonDefaults.buttonColors().disabledContainerColor,
            disabledContentColor = if (isExporting) MaterialTheme.colorScheme.onPrimary else ButtonDefaults.buttonColors().disabledContentColor,
        ),
        modifier = Modifier.fillMaxWidth().height(56.dp).testTag("export_button"),
    ) {
        AnimatedVisibility(visible = isExporting, enter = fadeIn(tween(150))) {
            CircularProgressIndicator(
                modifier = Modifier.padding(end = 12.dp).size(18.dp).testTag("export_spinner"),
                strokeWidth = 2.dp,
                color = MaterialTheme.colorScheme.onPrimary,
            )
        }
        Text(stringResource(if (isError) R.string.export_retry else R.string.export_button))
    }
}

@Composable
private fun MonthSwitcher(
    month: YearMonth,
    canGoBack: Boolean,
    canGoForward: Boolean,
    callbacks: ExportSheetCallbacks,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        IconButton(onClick = callbacks.onPreviousMonth, enabled = canGoBack, modifier = Modifier.testTag("export_previous")) {
            Icon(painterResource(R.drawable.ic_chevron_left), stringResource(R.string.export_previous_month))
        }
        Crossfade(targetState = month, animationSpec = FadeSpec, label = "month") { shown ->
            Text(
                text = shown.label(),
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.testTag("export_month"),
            )
        }
        IconButton(onClick = callbacks.onNextMonth, enabled = canGoForward, modifier = Modifier.testTag("export_next")) {
            Icon(painterResource(R.drawable.ic_chevron_right), stringResource(R.string.export_next_month))
        }
    }
}

@Composable
private fun ErrorBox() {
    Surface(
        color = MaterialTheme.colorScheme.errorContainer,
        shape = MaterialTheme.shapes.large,
        modifier = Modifier
            .fillMaxWidth()
            .semantics { liveRegion = LiveRegionMode.Polite }
            .testTag("export_error"),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // The icon is decoration; the text says the same thing, so color is not the only signal.
            Icon(
                painter = painterResource(R.drawable.ic_warning),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error,
            )
            Text(
                text = stringResource(R.string.export_error),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.error,
            )
        }
    }
}

private fun ExportUiState.monthOrNull(): YearMonth? = when (this) {
    is ExportUiState.Loading -> month
    is ExportUiState.Empty -> month
    is ExportUiState.Content -> summary.month
    is ExportUiState.Error -> summary.month
    ExportUiState.Hidden, is ExportUiState.ReadyToShare -> null
}

private val monthFormat = DateTimeFormatter.ofPattern("LLLL yyyy")

private fun YearMonth.label(): String = format(monthFormat)
