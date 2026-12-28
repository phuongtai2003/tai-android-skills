# Organizing files

Someone who opens the folder should see what the feature is made of. `preferences.md` and `conventions.md` win when they say how packages look.

- **More than about ten files in one folder:** group them into subfolders of at least two files. Fewer files need none.
- **Several screens:** one subfolder for each screen, with its screen, ViewModel, state and own parts.
- **One big screen:** the screen, ViewModel and state stay at the top. Each part of the screen gets a subfolder.
- **`components/`** holds only what several parts of this feature use. What several features use belongs in the shared UI module.
- **Name a folder after what it is about,** like `filter` or `chart`. Never `utils`, `helpers` or `misc`.
- **One main class or composable per file,** named like the file. Small private helpers stay with the code that uses them, and don't get a file of their own.
- **Tests** use the same folders as the code.

```
feature/expenses/
├── ExpensesScreen.kt
├── ExpensesViewModel.kt
├── ExpensesUiState.kt
├── filter/        FilterSheet.kt, FilterChips.kt, DateRange.kt
├── chart/         SpendingChart.kt, ChartAxis.kt
└── components/    ExpenseRow.kt, AmountText.kt
```

**A folder that is already flat:** put new files in the right subfolder, but don't move the old ones as part of a feature. Suggest it as a refactoring of its own.
