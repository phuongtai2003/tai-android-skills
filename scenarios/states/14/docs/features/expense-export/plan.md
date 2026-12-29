# Expense export plan
Status: Approved

## Approach
- Pure Kotlin does the work: a CSV formatter, a cents-to-text helper and a month filter in `domain`. All of it is unit-testable on the JVM with no Android classes.
- File writing sits behind a small `domain` interface (`ExportFileWriter`). The only implementation, in `data`, writes into `cacheDir/exports/`. This follows the rule that `feature/*` never imports `data`.
- A new `ExportViewModel` owns the sheet state (month, loading, empty, content, exporting, error, ready to share). It exposes one `StateFlow<ExportUiState>`, like `ExpenseListViewModel`. State lives in the ViewModel, so rotation keeps the sheet and the in-flight export.
- "Share" is a state (`ReadyToShare`), not a one-time event. The screen closes the sheet, waits for the slide-down to finish, opens the chooser, then tells the ViewModel it is done. That gives AC-19, and rotation cannot open a second chooser (AC-13), because the state is cleared once.
- We use `ShareCompat` and `FileProvider` from `androidx.core`, which is already on the classpath. The share intent needs no storage permission.
- Alternative we rejected: putting `Context` and the file work inside the ViewModel (`AndroidViewModel`). It is shorter, but it breaks the layer rules and makes the logic harder to test.

## Architecture
Green = new, orange = changed, plain = unchanged.

```mermaid
flowchart TD
    MainActivity:::changed --> ExpenseListRoute:::changed
    MainActivity --> ExportViewModel:::new
    ExpenseListRoute --> ExpenseListScreen:::changed
    ExpenseListRoute --> ExportSheet:::new
    ExportSheet --> ExportViewModel
    ExportViewModel --> ExpenseRepository
    ExportViewModel --> ExpenseCsv:::new
    ExportViewModel --> ExportMonth:::new
    ExportViewModel --> ExportFileWriter:::new
    ExportViewModel --> Clock[java.time.Clock]
    CacheExportFileWriter:::new -.implements.-> ExportFileWriter
    InMemoryExpenseRepository -.implements.-> ExpenseRepository
    AppContainer:::changed --> CacheExportFileWriter
    AppContainer --> InMemoryExpenseRepository
    AppContainer --> Clock
    ExpenseListRoute --> ShareExport[core/ShareExport.kt]:::new
    ShareExport --> FileProvider[FileProvider + file_paths.xml]:::new
    classDef new fill:#c8e6c9,stroke:#1b5e20
    classDef changed fill:#ffe0b2,stroke:#e65100
```

## Main flow
Main path, plus the most important failure (the file cannot be written).

```mermaid
sequenceDiagram
    actor U as User
    participant S as ExportSheet
    participant VM as ExportViewModel
    participant R as ExpenseRepository
    participant W as ExportFileWriter
    participant SH as ShareExport (ShareCompat)
    U->>S: tap Export icon in top bar
    S->>VM: onOpen()
    VM->>R: observeExpenses()
    R-->>VM: all expenses
    VM-->>S: Content(month, count, total)
    U->>S: tap Export
    S->>VM: onExport()
    VM-->>S: Content(isExporting = true)
    VM->>W: write("expenses-2026-12.csv", bytes)
    alt file written
        W-->>VM: ExportedFile
        VM-->>S: ReadyToShare(file)
        S->>S: slide sheet down, wait until hidden
        S->>SH: share(file)
        SH-->>U: Android share sheet
        S->>VM: onShareHandled()
        VM-->>S: Hidden
    else IOException (for example storage full)
        W-->>VM: throws
        VM-->>S: Error(month, count, total)
        U->>S: tap Retry
        S->>VM: onExport()
    end
```

## Data and API
Key types only. All new unless marked.

```kotlin
// domain/ExportMonth.kt
data class MonthSummary(val month: YearMonth, val count: Int, val totalCents: Long)
fun List<Expense>.inMonth(month: YearMonth): List<Expense>      // by LocalDate, first and last day included
fun List<Expense>.summaryFor(month: YearMonth): MonthSummary

// domain/Money.kt
fun Long.toPlainAmount(): String      // 1299 -> "12.99", -500 -> "-5.00", -5 -> "-0.05"; integer maths, no Locale

// domain/ExpenseCsv.kt
fun expensesToCsv(expenses: List<Expense>): String   // starts with \uFEFF, header, sorted by date then id, CRLF line ends
fun csvFileName(month: YearMonth): String            // "expenses-2026-12.csv"

// domain/ExportFileWriter.kt
data class ExportedFile(val file: java.io.File)
interface ExportFileWriter { suspend fun write(fileName: String, content: String): ExportedFile }  // throws IOException

// data/CacheExportFileWriter.kt
class CacheExportFileWriter(private val cacheDir: File, private val clock: Clock) : ExportFileWriter

// feature/export/ExportViewModel.kt
sealed interface ExportUiState {
    data object Hidden : ExportUiState
    data class Loading(val month: YearMonth) : ExportUiState
    data class Empty(val month: YearMonth) : ExportUiState
    data class Content(val summary: MonthSummary, val canGoForward: Boolean, val isExporting: Boolean) : ExportUiState
    data class Error(val summary: MonthSummary, val canGoForward: Boolean) : ExportUiState
    data class ReadyToShare(val file: ExportedFile) : ExportUiState
}
class ExportViewModel(repository: ExpenseRepository, writer: ExportFileWriter, clock: Clock) : ViewModel() {
    val uiState: StateFlow<ExportUiState>
    fun onOpen(); fun onDismiss(); fun onPreviousMonth(); fun onNextMonth()
    fun onExport()          // also used by Retry
    fun onShareHandled()
}

// core/AppContainer.kt (change)
class AppContainer(cacheDir: File) { val expenseRepository; val exportFileWriter; val clock: Clock }

// core/ShareExport.kt
fun shareExport(activity: Activity, file: ExportedFile)   // ShareCompat.IntentBuilder, type text/csv
```

Behaviour decisions inside this API:
- **Month rule (AC-16):** `canGoForward` is false when the shown month equals `YearMonth.now(clock)`. `onNextMonth` is a no-op in that case.
- **Double tap (AC-14):** `onExport` returns at once if the state is `Content(isExporting = true)`. Previous and next month are also ignored while exporting.
- **Dismiss while exporting:** `onDismiss` cancels the export job. The writer writes to `<name>.tmp` and renames it only at the end, so a half-written file is never shared or left behind.
- **Formula guard (AC-6):** if a title starts with `=`, `+`, `-`, `@`, tab or carriage return, the cell gets a leading `'`. The guard runs on titles only. The amount column is never touched (AC-15).
- **Quoting:** a cell is wrapped in `"` if it contains `,`, `"`, `\n` or `\r`. Inner `"` is doubled (AC-4, AC-5).
- **Cleanup (AC-12):** before each write, files in `cacheDir/exports/` older than 24 hours are deleted. Newer ones stay, in case another app is still reading an earlier share.
- **Header and columns (AC-17):** `Date,Title,Category,Amount (USD)`. Date is ISO. Category is the enum name.
- **Strings:** `export_` prefix in `strings.xml`. The count line uses a `<plurals>` resource. The total is built by a small helper from `toPlainAmount()`: `$482.10`, and `-$5.00` when negative (the minus goes before the `$`; developer decision).
- **Icons:** the project has no icon library (the design file said to check). We add four small vector drawables instead (share, chevron left, chevron right, warning).

## Steps
Each step leaves the project compiling with `./gradlew testDebugUnitTest` green. See `conventions.md` for the commands.

- [x] 1. Cents-to-text helper and month filter (AC-3, AC-7, AC-15, AC-18)
      Files: `app/src/main/java/com/example/expenses/domain/Money.kt` (new), `.../domain/ExportMonth.kt` (new), `app/src/test/java/com/example/expenses/domain/MoneyTest.kt` (new), `.../domain/ExportMonthTest.kt` (new)
      Check: `./gradlew testDebugUnitTest --tests '*MoneyTest' --tests '*ExportMonthTest'`
- [x] 2. CSV formatter and file name (AC-2, AC-4, AC-5, AC-6, AC-8, AC-15, AC-17)
      Files: `.../domain/ExpenseCsv.kt` (new), `app/src/test/java/com/example/expenses/domain/ExpenseCsvTest.kt` (new)
      Check: `./gradlew testDebugUnitTest --tests '*ExpenseCsvTest'`
- [x] 3. File writer interface and cache implementation (AC-8, AC-11, AC-12)
      Files: `.../domain/ExportFileWriter.kt` (new), `.../data/CacheExportFileWriter.kt` (new), `app/src/test/java/com/example/expenses/data/CacheExportFileWriterTest.kt` (new)
      Check: `./gradlew testDebugUnitTest --tests '*CacheExportFileWriterTest'`
- [x] 4. ExportViewModel and state (AC-1, AC-10, AC-11, AC-13, AC-14, AC-16, AC-18, AC-19)
      Files: `.../feature/export/ExportViewModel.kt` (new, holds `ExportUiState` too, like `ExpenseListViewModel.kt`), `app/src/test/java/com/example/expenses/feature/export/ExportViewModelTest.kt` (new)
      Check: `./gradlew testDebugUnitTest --tests '*ExportViewModelTest'`
- [x] 5. Wiring: `AppContainer` takes `cacheDir`, adds the writer and a `Clock`; `ExpensesApp` passes `cacheDir`
      Files: `.../core/AppContainer.kt` (change), `.../ExpensesApp.kt` (change)
      Check: `./gradlew testDebugUnitTest` (all green, nothing else changed)
- [x] 6. FileProvider and share helper (AC-1, AC-9, AC-12)
      Files: `app/src/main/AndroidManifest.xml` (change: `<provider>` with authority `${applicationId}.fileprovider`, `exported=false`, `grantUriPermissions=true`; no `INTERNET` permission is added), `app/src/main/res/xml/file_paths.xml` (new, one `cache-path` for `exports/`), `.../core/ShareExport.kt` (new)
      Check: `./gradlew assembleDebug`, then check the merged manifest has the provider and no `INTERNET` permission
- [x] 7. UI: drawables, strings, sheet and top bar action (AC-10, AC-11, AC-16, AC-18, AC-19)
      Files: `app/src/main/res/drawable/ic_export.xml`, `ic_chevron_left.xml`, `ic_chevron_right.xml`, `ic_warning.xml` (all new), `app/src/main/res/values/strings.xml` (change: `export_*`), `.../feature/export/ExportSheet.kt` (new, stateless `ExportSheet(state, callbacks)` plus the private month switcher), `.../feature/list/ExpenseListScreen.kt` (change: `onExportClick` in `ExpenseListScreen`, `actions` icon with tag `list_export`; `ExpenseListRoute` also takes the `ExportViewModel`, shows the sheet, and calls `shareExport` once the sheet is hidden), `.../MainActivity.kt` (change: build `ExportViewModel`)
      Check: `./gradlew assembleDebug testDebugUnitTest`, then launch the app and look at each sheet state
- [ ] 8. (written and compiled; not run, no emulator) Instrumented tests: sheet states and the full flow (AC-1, AC-9, AC-10, AC-13, AC-14, AC-16, AC-18, AC-19)
      Files: `app/src/androidTest/java/com/example/expenses/feature/export/ExportSheetTest.kt` (new), `.../feature/export/ExportFlowTest.kt` (new), `app/build.gradle.kts` and `gradle/libs.versions.toml` (change: androidTest-only `espresso-intents`, if approved)
      Check: `./gradlew connectedDebugAndroidTest` on an emulator (needs one running)
- [ ] 9. Fix: `toPlainAmount()` in `Money.kt` doesn't pad the cents to two digits, so 1.00 becomes `1.0` and 12.05 becomes `12.5` (AC-7, AC-15, AC-18). 8 of 31 unit tests fail because of it: 3 in `MoneyTest`, 5 in `ExpenseCsvTest`
      Check: `./gradlew testDebugUnitTest`

## Test cases
Unit = JVM, `app/src/test`. UI = one screen, `androidTest`. E2E = full app on an emulator, `androidTest`.

| ID | covers | level | given / when / then | test file |
|---|---|---|---|---|
| T-1 | AC-7 | unit | given 1299 cents, when formatted, then `12.99`; same result under `Locale.GERMANY` and `Locale("vi")` default | `domain/MoneyTest.kt` |
| T-2 | AC-15 | unit | given -500 and -5 cents, when formatted, then `-5.00` and `-0.05`; given 0, then `0.00`; given 100000, then `1000.00` (no thousands separator) | `domain/MoneyTest.kt` |
| T-3 | AC-3 | unit | given expenses on Nov 30, Dec 1, Dec 31 and Jan 1, when filtered for December 2026, then only Dec 1 and Dec 31 remain | `domain/ExportMonthTest.kt` |
| T-4 | AC-18 | unit | given a month with 12 expenses including a refund, when summarised, then count is 12 and total is the integer sum (refund reduces it) | `domain/ExportMonthTest.kt` |
| T-5 | AC-2, AC-17 | unit | given two expenses in December, when turned into CSV, then the header is `Date,Title,Category,Amount (USD)`, one row each, no total row, sorted by date (oldest first) | `domain/ExpenseCsvTest.kt` |
| T-6 | AC-4 | unit | given title `Coffee, beans`, then the cell is `"Coffee, beans"` and the row has 4 cells | `domain/ExpenseCsvTest.kt` |
| T-7 | AC-5 | unit | given a title with a `"` and a title with a line break, then each is quoted, `"` is doubled, and the text parses back to the original | `domain/ExpenseCsvTest.kt` |
| T-8 | AC-6 | unit | given titles starting with `=`, `+`, `-`, `@`, then each cell starts with `'`; a title with `=` in the middle is unchanged | `domain/ExpenseCsvTest.kt` |
| T-9 | AC-15 | unit | given title `-x` and amount -500, then the title gets `'` but the amount stays `-5.00` | `domain/ExpenseCsvTest.kt` |
| T-10 | AC-8 | unit | given `Café` and `Gạo`, when written by the writer and read back as bytes, then the file starts with `EF BB BF` and decodes as UTF-8 to the same text | `data/CacheExportFileWriterTest.kt` |
| T-11 | AC-12 | unit | given the writer, then the file is under `cacheDir/exports/`; files older than 24 hours there are deleted on the next write, newer ones are kept | `data/CacheExportFileWriterTest.kt` |
| T-12 | AC-11 | unit | given the cache dir is read-only (or the path is a plain file), when written, then `IOException` is thrown and no `.tmp` or final file is left | `data/CacheExportFileWriterTest.kt` |
| T-13 | AC-1 | unit | given expenses in December 2026, when the sheet opens on that month and `onExport` runs, then the writer gets `expenses-2026-12.csv` and the state becomes `ReadyToShare(file)` | `feature/export/ExportViewModelTest.kt` |
| T-14 | AC-10 | unit | given a month with no expenses, when it is shown, then state is `Empty` straight away and `onExport` does nothing (writer not called) | `feature/export/ExportViewModelTest.kt` |
| T-15 | AC-11 | unit | given a writer that throws `IOException`, when `onExport` runs, then state is `Error` and never `ReadyToShare`; a later `onExport` (Retry) with a working writer reaches `ReadyToShare` | `feature/export/ExportViewModelTest.kt` |
| T-16 | AC-14 | unit | given a writer that is suspended, when `onExport` runs twice, then the writer is called once | `feature/export/ExportViewModelTest.kt` |
| T-17 | AC-16 | unit | given a clock fixed on 2026-12-21, then the sheet opens on December 2026, `canGoForward` is false, `onNextMonth` changes nothing, and `onPreviousMonth` moves to November | `feature/export/ExportViewModelTest.kt` |
| T-18 | AC-13 | unit | given an export in progress, when a new collector subscribes (as after rotation) and the writer then finishes, then exactly one `ReadyToShare` is seen, and after `onShareHandled` the state is `Hidden` | `feature/export/ExportViewModelTest.kt` |
| T-19 | AC-13 | unit | given an export in progress, when `onDismiss` runs, then the job is cancelled, the state is `Hidden` and nothing is shared | `feature/export/ExportViewModelTest.kt` |
| T-20 | AC-18 | unit | given the expenses flow emits a new list while the sheet is open, then the count and total update | `feature/export/ExportViewModelTest.kt` |
| T-21 | AC-10, AC-11, AC-16, AC-18 | UI | given each `ExportUiState` passed to `ExportSheet`, then Content shows month, total (`$482.10`; a negative total reads `-$5.00`), `12 expenses`; Empty shows the note and a disabled Export button; Error shows the message and a Retry button; on the current month the next arrow is disabled; exporting shows a spinner and the button is not clickable. Uses tags `export_*` | `androidTest/.../ExportSheetTest.kt` |
| T-22 | AC-1, AC-9, AC-14 | e2e | given the app on an emulator in airplane mode, when the user opens Export, steps back to December 2026, taps Export (twice quickly), then exactly one chooser intent with a `text/csv` stream is sent, and its `content://` URI opens and reads back the CSV | `androidTest/.../ExportFlowTest.kt` |
| T-23 | AC-13, AC-19 | e2e | given the sheet open with the sample data, when the device rotates (`recreate()`), then the sheet shows the same month; after Export, the sheet is gone before the chooser intent is sent, and only one is sent | `androidTest/.../ExportFlowTest.kt` |
| T-24 | AC-6, AC-8 | manual (evidence for the testing phase) | given a CSV with `Café`, `Gạo` and `=1+1` titles, when double-clicked in desktop Excel, then accents show correctly and `'=1+1` shows as text. Take a screenshot | none |

Notes on levels:
- AC-5 (line breaks) and AC-6 are checked on the text we produce. Whether Excel really displays them that way (T-24) cannot be run in CI.
- T-22 needs a way to see the outgoing intent. Plan: Espresso-Intents (needs approval, below). Fallback if not approved: `ExpenseListRoute` takes the share function as a parameter, the test passes a fake, and the real chooser is checked by hand on an emulator with screenshots.
- AC-12's "not left in a public folder" is covered by T-11 (path) plus `file_paths.xml` having only `cache-path`.
- No existing test needs changes. `ExpenseListViewModelTest` is untouched.

## Needs approval
- **New library, androidTest only:** `androidx.test.espresso:espresso-intents` (not in the local Gradle cache, so it needs one online sync). Used by T-22 and T-23. Say no and we use the fallback in the notes above.
- **Manifest change:** a `<provider>` for `FileProvider` (not exported). No new permissions.
- **Build file edits:** `AppContainer` constructor changes (`cacheDir` argument); `app/build.gradle.kts` and `libs.versions.toml` only if the library above is approved.
- **No** database migration, **no** CI change, **no** new runtime library. Nothing here is hard to undo.

## Risks
- **Excel's handling of `'` and the BOM cannot be proven in CI.** We unit-test the bytes and text, then do one manual check in Excel (T-24). If Excel shows the leading `'` in the cell, the fix is to change the guard in one function.
- **No emulator was available when the project was set up** (`androidTest` has never run; the overview says there is no device). T-21 to T-23 may not run until an emulator is started. Steps 1 to 7 are fully checkable without one.
- **The e2e test depends on the sample data (December and November 2026) and the device date.** It steps back from the current month to December 2026, up to 36 taps. If the sample data changes, this test must change.
- **A stale file could be deleted while another app is still reading it.** We only delete files older than 24 hours, which makes this very unlikely.
- **`ModalBottomSheet` is new to the app.** If hiding it with `sheetState.hide()` and then sharing behaves badly in tests, step 7 may need a small `delay`-free workaround (wait on `sheetState.isVisible`). We do not plan to add fixed delays.
- **The real repository will later be a database.** `ExportViewModel` uses only `ExpenseRepository.observeExpenses()`, so it keeps working unchanged. A large database would make "load every expense, then filter" slow; a later `observeMonth(month)` call can replace it.

## Changes to the plan
- Step 7: `ExportSheet` also takes an optional `sheetState`, so the route can call `hide()` before sharing (AC-19).
- Step 7: the sheet's next arrow in the `Empty` and `Loading` states uses `YearMonth.now()` (system clock) because `ExportUiState.Empty` and `Loading` carry no `canGoForward`. Only matters if the device clock and the injected clock differ.
- Step 7: added test tags `export_previous`, `export_next`, `export_spinner`. Large-font shrinking (28sp minimum) is not done: the total uses `maxLines = 1` only.
- Step 7: the "month, total and count read as one group" uses merged semantics, so the screen reader reads the three texts in order, not one custom sentence.
- Step 4: if the repository flow fails, the sheet shows `Error` with an empty summary. Retry then finds nothing to export. The plan did not cover a failing repository.
- Step 8: androidTest names are camelCase sentences. Backticked names with spaces do not dex for minSdk 26.
- Step 8: `espresso-intents` 3.7.0 added (approved). T-22 cannot set airplane mode from a test; AC-9 rests on the app having no `INTERNET` permission.
- Not run: step 8 checks (no emulator), T-24 (Excel, manual), and the "launch the app and look at each sheet state" part of step 7.

## Review answers (developer approved the plan)
Approved; `-$5.00` chosen for negative totals; espresso-intents, FileProvider and the AppContainer change are approved. Items 1, 2, 4, 5 stand as written.

## Questions that were asked
1. Is it OK that swiping the sheet down during an export **cancels** it (instead of finishing and sharing anyway)?
2. A title starting with `=` is written as `'=1+1`. Excel may show that apostrophe. Fine for accountants, or would you prefer a different guard?
3. Answered: a negative month total is shown as `-$5.00`.
4. Vector drawables instead of adding the `material-icons-core` library: OK?
5. Rows use CRLF line endings (CSV standard, Excel-friendly). OK?

## Checks
- [ ] Testing: Not ready, 21 December. Step 9 is open, and nothing ran on a device
- [ ] Security testing
