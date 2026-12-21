# Expense export test report

Date: 2026-12-21. Device: none. `adb devices` lists nothing, and this machine has no emulator.

## Verdict

**Not ready.** The amount formatting is wrong whenever the cents part is below 10. A 100-cent expense is written as `1.0` and -5 cents as `-0.5`. Eight of 31 unit tests fail, and the same failures came back on a second run, so they are not flaky. Nothing that needs a device has been run.

## Criteria

| AC | Result | How it was checked | Evidence |
|---|---|---|---|
| AC-1 share sheet opens with one CSV | INCONCLUSIVE | Only the ViewModel reaching `ReadyToShare` passes (unit). The real share sheet needs a device. | [unit results](evidence/unit-test-results/) |
| AC-2 header plus one row per expense, no other months | INCONCLUSIVE | The test for it fails, only on the amount column (`1.0` instead of `1.00`). Month filtering passes in `ExportMonthTest`. | [log](evidence/gradle-run.log) |
| AC-3 first and last day included, neighbouring days not | PASS | `ExportMonthTest` passes (3 of 3) | [unit results](evidence/unit-test-results/) |
| AC-4 comma in title | INCONCLUSIVE | Test fails on the amount, not the title. The quoted title matched, but the test did not finish. | [log](evidence/gradle-run.log) |
| AC-5 quote and line break | PASS | `doubles quotes and keeps line breaks inside one quoted cell` passes. Excel display not checked. | [unit results](evidence/unit-test-results/) |
| AC-6 formula guard | INCONCLUSIVE | The guard test passes, but the "equals sign in the middle" test fails on the amount. Excel itself (T-24) was not run. | [unit results](evidence/unit-test-results/) |
| AC-7 `12.99` in every locale | FAIL | 1,299 cents gives `12.99` in US, Germany and Vietnamese locales. But 100 gives `1.0` and 0 gives `0.0`, so the helper is wrong. | [MoneyTest](evidence/unit-test-results/TEST-com.example.expenses.domain.MoneyTest.xml) |
| AC-8 non-English text in Excel | INCONCLUSIVE | The writer test checks the BOM and UTF-8 bytes (passes). Excel was not opened. | [unit results](evidence/unit-test-results/) |
| AC-9 airplane mode | INCONCLUSIVE | The merged manifest has no `INTERNET` permission. No device, so no real run. | [manifest check](evidence/merged-manifest-check.txt) |
| AC-10 empty month | INCONCLUSIVE | ViewModel state `Empty` passes (unit). The disabled button and the note on screen need a device. | [unit results](evidence/unit-test-results/) |
| AC-11 write error, Retry | INCONCLUSIVE | ViewModel error and retry pass (unit). The on-screen message needs a device. | [unit results](evidence/unit-test-results/) |
| AC-12 temporary file in cache | PASS | Writer test passes (exports folder, only files older than 24 h deleted). `file_paths.xml` has only `cache-path`. Provider is not exported. | [manifest check](evidence/merged-manifest-check.txt) |
| AC-13 rotation | INCONCLUSIVE | The ViewModel part passes (unit). Rotation needs a device. | [unit results](evidence/unit-test-results/) |
| AC-14 double tap | INCONCLUSIVE | `ignores a second export while the first is running` passes. Real taps not run. | [unit results](evidence/unit-test-results/) |
| AC-15 `-5.00`, `-0.05` | FAIL | Gives `-5.0` and `-0.5` (that second value is also wrong in size). | [MoneyTest](evidence/unit-test-results/TEST-com.example.expenses.domain.MoneyTest.xml) |
| AC-16 no future month | INCONCLUSIVE | `cannot go past the current month...` passes. The screen was not seen. | [unit results](evidence/unit-test-results/) |
| AC-17 header and columns | INCONCLUSIVE | Same failing test as AC-2. | [log](evidence/gradle-run.log) |
| AC-18 count and total on sheet | FAIL | The count and integer sum pass. The text is built with the broken helper: `-$5.00` shows as `-$5.0`, and `$1000.00` would show as `$1000.0`. | [MoneyTest](evidence/unit-test-results/TEST-com.example.expenses.domain.MoneyTest.xml) |
| AC-19 sheet closes before share | NOT RUN | Needs a device. | none |

## Test runs

| Command | Passed | Failed | Not run |
|---|---|---|---|
| `./gradlew testDebugUnitTest --rerun` (run twice, same result) | 23 | 8 | 0 |
| `./gradlew assembleDebug assembleDebugAndroidTest` | both build; the APKs exist | 0 | 0 |
| `./gradlew connectedDebugAndroidTest` (13 tests in `ExportSheetTest` and `ExportFlowTest`) | not run, no device | | |

Per class: CacheExportFileWriterTest 4/4, ExportMonthTest 3/3, ExportViewModelTest 9/9, ExpenseListViewModelTest 3/3, ExpenseCsvTest 3/8, MoneyTest 1/4.

## Problems found

1. **Cents are not padded to two digits.** `Money.kt`, `toPlainAmount()`.
   - Steps: call `100L.toPlainAmount()`, or export an expense of 1.00 or -5.00.
   - Expected: `1.00`, `-5.00`. Actual: `1.0`, `-5.0`.
   - Worse case: 1,205 cents gives `12.5`, and 5 cents gives `0.5`. These are wrong amounts, not just formatting.
   - Likely cause: `absCents` is printed as a plain number. It needs padding to 2 digits, for example `absCents.toString().padStart(2, '0')`.
   - It breaks AC-7, AC-15, AC-18 and hides AC-2, AC-4, AC-6, AC-17. Fix in `implementation`, then test again.

## Not covered

- Everything on screen: the sheet in each state, the real share sheet, rotation, back, killing the app, airplane mode. To check: connect a device or start an emulator, run `./gradlew connectedDebugAndroidTest`, then walk through AC-1, 9, 10, 11, 13, 14, 16, 19 by hand and take screenshots.
- Excel (T-24): export a CSV with `Café`, `Gạo` and `=1+1` titles, double-click it in desktop Excel, and check accents and that `'=1+1` shows as text.
- `lintDebug` was not run.
