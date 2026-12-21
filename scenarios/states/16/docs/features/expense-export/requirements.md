# Expense export (monthly CSV)
Status: Clarified

## Summary
Users pick a month, tap Export, and get a CSV file of that month's expenses. They share it through the normal Android share sheet (email, Drive and so on). Accountants open the file in Excel. The whole thing works with no internet. The goal is to let users get their data out of the app and into an accountant's hands.

## Flow
Main path:
1. The user is on the expense list ("My expenses").
2. The user opens the export action and picks a month (for example "December 2026").
3. The user taps Export.
4. The app writes a CSV file with every expense dated in that month, then a final "Total" row with the month's sum. This is done on the device only.
5. The Android share sheet opens with the file attached. The user picks email, Drive or another app.

Other paths:
- Month has no expenses: tell the user there is nothing to export for that month. No file is created and no share sheet opens.
- Could not create the file (for example the device is out of storage): show an error message with a Retry button. No partial file is shared.
- User closes the share sheet without choosing an app: nothing else happens. They can tap Export again.
- User leaves the screen or rotates the device while exporting: the export finishes or is cancelled cleanly. It never crashes and never shares a half-written file.
- No internet: no different from the main path. The file is made locally. Sending it by email or Drive is up to the target app, which may queue it until the device is online.

## Acceptance criteria
- AC-1 Given the user has expenses in December 2026, when they pick December 2026 and tap Export, then the share sheet opens with one CSV file attached.
- AC-2 Given the exported file, when it is opened, then it has a header row and one row per expense in the chosen month, and no rows from other months. The only extra row is the total row at the bottom (AC-20).
- AC-3 Given an expense dated on the first or last day of the month, when that month is exported, then it is included. An expense dated on the last day of the previous month or the first day of the next month is not.
- AC-4 Given an expense titled `Coffee, beans` (it contains a comma), when exported, then the title stays in one cell, with no extra columns.
- AC-5 Given a title that contains a double quote or a line break, when exported, then it appears in one cell with the original characters intact.
- AC-6 Given a title that starts with `=`, `+`, `-` or `@`, when the file is opened in Excel, then the text is shown as text and is never run as a formula.
- AC-7 Given an amount of 1,299 cents, when exported, then the amount cell reads `12.99` in every device language. The decimal separator is always a dot, with no thousands separator.
- AC-8 Given the file is opened in Excel, when it contains non-English characters (for example "Café" or "Gạo"), then they display correctly.
- AC-9 Given the device is in airplane mode, when the user exports, then the file is created and the share sheet opens, with no network error.
- AC-10 Given a month with no expenses, when the user picks that month, then a "nothing to export" note shows straight away, the Export button is disabled, and no file can be created. (Changed from "when the user taps Export" after the design talk.)
- AC-11 Given file creation fails, when the user taps Export, then an error message with a Retry button appears and no share sheet opens.
- AC-12 Given the export is done, when the user checks the app's storage, then the exported file is a temporary file the app can clean up. It is not left in a public folder.
- AC-13 Given the export is running, when the user rotates the device, then no crash happens and no duplicate share sheet opens.
- AC-14 Given the export is running, when the user taps Export again, then the second tap is ignored: one file, one share sheet.
- AC-15 Given an expense of -500 cents, when exported, then the amount cell reads `-5.00` as a number. The formula guard in AC-6 applies to titles only, never to the amount column. -5 cents reads `-0.05`.
- AC-16 Given the month picker, when it opens, then it offers the current month and earlier months only. No future month can be picked. The current month is taken from the device date.
- AC-17 Given an exported file, when it is opened, then the header row is `Date,Title,Category,Amount (USD)` and columns are separated by commas. (Changed: it used to say "no total row"; see AC-20.)
- AC-18 Given the month sheet is open, when a month is shown, then the sheet shows how many expenses that month has and their total in USD, worked out from integer cents (no floating point). Refunds reduce the total. The file's total row (AC-20) shows the same number, without the `$`. (Added from design; changed when the total row was added to the file.)
- AC-19 Given the export succeeded, when the share sheet is about to open, then the month sheet has already closed. (Added from design.)
- AC-20 Given a month with expenses, when the file is opened, then the last row has `Total` in the first column (Date), the Title and Category cells empty, and the sum of all that month's amounts in the Amount column, for example `Total,,,482.10`. The sum is worked out from integer cents, written like every other amount (dot, two decimals, no thousands separator, AC-7), and refunds reduce it, so it can be negative (`-5.00`) or zero (`0.00`). It is the same number the month sheet shows (AC-18). The formula guard (AC-6) does not apply to it. (Added after accounting feedback.)
- AC-21 Given an expense with category FOOD, TRAVEL, HOME or OTHER, when exported, then the Category cell reads `Food`, `Travel`, `Home` or `Other`. The words are the same in every device language. (Added after accounting feedback.)

## Constraints
- Offline only. The export must not call any server.
- The receiving app must be able to read the file without the user granting storage permissions to our app.
- Accountants use Excel, so the file must open correctly in Excel by double-click, with no import wizard.
- Expense data is personal financial data. The file should only reach apps the user picks in the share sheet. Do not log expense contents.
- The app supports Android 8.0 and up (min SDK 26, target SDK 36).

## Feasibility
Verdict: **feasible if** the app first stores expenses somewhere real. Today the data lives in memory and is lost when the app closes (see the first row below). The export itself is straightforward.

| Need | What we found | OK, risk or blocked |
|---|---|---|
| Read expenses for a month | `ExpenseRepository.observeExpenses()` returns all expenses as a Flow. Each `Expense` has `date: LocalDate` and `amountCents: Long`, so filtering by month is easy. | OK |
| Expense data that survives restarts | The only repository is `InMemoryExpenseRepository`, and it holds 3 sample rows. Real user data is not saved at all. Export works on it, but there is nothing real to export until a real store exists. | Risk. Not blocked for this feature, but the developer should confirm what is planned. |
| Currency | `Expense` has no currency field. Amounts are shown as plain numbers. A CSV for accountants usually needs to say which currency. | Risk. See open questions. |
| Write a file offline | Plain file writing to the app's cache folder. No network and no permission needed. | OK |
| Share the file | Android's share sheet (`ACTION_SEND`) with a content link from `FileProvider`. This works on API 26 to 36 and needs no storage permission. The manifest has no `FileProvider` yet, so one must be added. | OK |
| Excel compatibility | Excel reads UTF-8 CSV correctly if the file starts with a byte-order mark (BOM). Without it, accented text is garbled. Excel in some regions (for example much of Europe) expects `;` as the separator, so a comma file may open in a single column there. | Risk. See open questions. |
| Formula injection | Excel runs cells starting with `=`, `+`, `-`, `@`. Titles are free text typed by users, so they must be neutralised. | OK, with a rule (AC-6) |
| Month picker UI | None exists. The list screen is a simple `Scaffold` and `TopAppBar` with no actions. There is also no "add expense" screen, only a view model. | OK. New UI is needed. |
| Breaks anything existing? | No stored data format changes. No old app versions are affected. Only the list screen gets a new action. | OK |
| Time zones and dates | Dates are `LocalDate` with no time, so there are no time-zone problems when picking a month. | OK |

## Tech choices
| Decision | Options | Recommended | Why |
|---|---|---|---|
| Write the CSV | A) Hand-written writer (about 30 lines) B) A CSV library | A | Format is simple (one fixed header). The rules we need (quotes, BOM, formula guard) are small. No new dependency. |
| Share mechanism | A) `ACTION_SEND` + `FileProvider` B) Save to Downloads with MediaStore, then let the user share C) Storage Access Framework "Save as" | A | It is the one-tap flow the developer described. It needs no permission and works offline. B and C could be a later add-on for "save to device". |
| File location | A) App cache folder B) App files folder | A | The file is a throwaway copy. The system can clean it up. Old exports must not pile up. |
| File encoding | A) UTF-8 with BOM B) UTF-8 without BOM C) UTF-16 / Windows-1252 | A | Excel needs the BOM for UTF-8. It also works in other tools. |
| Separator | A) Comma B) Semicolon C) Tab | A (pending the open question) | Standard CSV. Needs a decision on regional Excel. See open questions. |
| Amount format | A) `12.99` (dot, 2 decimals, no symbol) B) Locale format | A | Locale formats break parsing in Excel. Accountants can set cell formats themselves. Make this from integer cents with no floating-point maths (the list screen's `"%.2f".format(cents / 100.0)` is locale-dependent and should not be copied). |
| Month input | A) Month picker built with Compose Material 3 (already in project) B) Library | A | Nothing new to add. |
| New libraries | None | None | `FileProvider` is part of AndroidX core, which Compose and the activity library already pull in. |

## Out of scope
- Exporting a date range, or all data at once.
- Exporting as Excel (.xlsx) or PDF.
- Saving to the Downloads folder.
- Filtering by category.
- Importing data back in.
- Building the real database or the "add expense" screen.
- Sending the file from our own server.

## Assumptions
- One file per month; users repeat the export for other months.
- All amounts are in USD (D-7). There is no currency column.
- The CSV columns are: date, title, category, amount. Date is written as `2026-12-01` (ISO format). The category is written as a fixed English word (Food, Travel, Home, Other, AC-21), not a translated label and not the stored name.
- Rows are sorted by date, oldest first. The total row is always last (AC-20).
- The total row is plain text and numbers, not an Excel formula, so it opens the same everywhere.
- A person who selects the whole Amount column in Excel and adds it up will count the total twice. Accounting asked for the row, so we accept that; they can leave it out of a selection.
- The category words live in one place in code, independent of the app's screens. If the app is translated later, the file stays in English unless someone decides otherwise.
- Users already have an email or Drive app on the device. Whatever the share sheet shows is acceptable.
- The month picker starts on the current month and goes back only (D-11).
- The app may still hold only in-memory data when this ships (D-6). Export works on whatever the repository returns.
- The "Excel opens it" requirement means desktop or mobile Excel with a default regional setting. Other spreadsheet apps are a bonus.

## Open questions
None left that would change what we build.

## Decisions
Answered from the code and project docs (no need to ask the developer; they can overrule):
- D-1 (overruled by D-14) The category is written as the enum name (FOOD, TRAVEL, HOME, OTHER). The app has only one language (`strings.xml` has no translations) and the enum name is stable. Revisit if translations are added. (was open question 6)
- D-2 The user can pick any month, including empty ones. AC-10 already covers the empty case, and there is no store to ask which months have data. (was open question 7)
- D-3 The export action goes in the `TopAppBar` of the list screen and opens a month picker. There is no navigation library, so no new screen. (follows `.claude/rules/conventions.md`; state is a sealed UI state with a `StateFlow`, no `LiveData`)
- D-4 Double tap on Export is ignored while an export runs (AC-14). The conventions have no other rule for it.
- D-5 Filename is `expenses-2026-12.csv` with no prefix, unless the developer says otherwise. (open question 4, kept as a default)
Answered by the developer:
- D-6 Persistence is not part of this feature. Export ships on `InMemoryExpenseRepository`; the database comes later. (was Q1)
- D-7 One fixed currency, USD, shown in the header as `Amount (USD)`. No currency column. (Q2)
- D-8 The separator is always a comma. The accountants are in the US. (Q3)
- D-9 Columns are Date, Title, Category, Amount. (Q5, Q6) The "No total row" part is overruled by D-13.
- D-10 Amounts can be negative (refunds) and stay numbers. (Q7)
- D-11 The month picker offers months up to the current one, no future months. This changes D-2: empty past months are still allowed. (new)
- D-12 The developer confirmed D-1 to D-5.
Changed by the developer after the feature was built (accounting feedback):
- D-13 The file ends with a total row: `Total` in the first column, the sum in the amount column (AC-20). This overrules the "no total row" part of D-9 and the old AC-17. The developer did not say what goes in the Title and Category cells; we leave them empty (default, they can overrule).
- D-14 Categories are written as Food, Travel, Home, Other (AC-21). This overrules D-1.
