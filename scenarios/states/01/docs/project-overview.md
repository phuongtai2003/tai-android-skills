# Expenses overview

## What the app does
A small Compose app that shows a list of expenses (title, category, date, amount). The list has loading, empty, error and content states. Data lives in memory only and starts with three sample expenses. An "add expense" ViewModel exists, but there is no add screen yet.

## Modules
One Gradle module, `:app`. Layers are separated by package, not by module.

```mermaid
graph TD
    MainActivity --> ExpenseListRoute
    ExpenseListRoute --> ExpenseListViewModel
    ExpenseListViewModel --> ExpenseRepository
    AddExpenseViewModel --> ExpenseRepository
    InMemoryExpenseRepository -.implements.-> ExpenseRepository
    AppContainer --> InMemoryExpenseRepository
    ExpensesApp --> AppContainer
    MainActivity --> AppContainer
```

Packages under `com.example.expenses`:
- `core`: `AppContainer` (hand-written dependency holder) and `ExpensesTheme`.
- `domain`: `Expense`, `ExpenseId`, `Category`, and the `ExpenseRepository` interface.
- `data`: `InMemoryExpenseRepository`.
- `feature/list`, `feature/add`: one package per screen (ViewModel, UI state, composables).

## Tech stack
| Area | Library | Version |
|---|---|---|
| Android Gradle Plugin | com.android.application | 9.5.3 |
| Language | Kotlin (+ Compose compiler plugin) | 2.4.21 |
| UI | Compose BOM, Material 3 | 2026.11.01 |
| Lifecycle | viewmodel-compose, runtime-compose | 2.11.0 |
| Lifecycle (legacy) | livedata-ktx | 2.11.0 |
| Async | kotlinx-coroutines-test (tests only; coroutines come in through lifecycle) | 1.11.0 |
| Unit tests | JUnit 4 | 4.13.2 |
| SDK | minSdk 26, targetSdk 36, compileSdk 37.1 | |

No Hilt/Koin, no Room, no network, no navigation library, no flavors.

## How one feature works: expense list
1. `MainActivity` gets `AppContainer` from `ExpensesApp`, builds `ExpenseListViewModel` with `container.expenseRepository`, and shows `ExpenseListRoute` inside `ExpensesTheme`.
2. `feature/list/ExpenseListScreen.kt`: `ExpenseListRoute` collects `viewModel.uiState` with `collectAsStateWithLifecycle()` and passes it to the stateless `ExpenseListScreen(state)`.
3. `feature/list/ExpenseListViewModel.kt`: `uiState` is a `StateFlow<ExpenseListUiState>` (`Loading`, `Empty`, `Error`, `Content`). It maps `repository.observeExpenses()`, turns failures into `Error` with `catch`, and uses `stateIn(WhileSubscribed(5_000), Loading)`.
4. `domain/ExpenseRepository.kt`: interface returning `Flow<List<Expense>>`.
5. `data/InMemoryExpenseRepository.kt`: a `MutableStateFlow` with sample data.
6. Test: `app/src/test/.../feature/list/ExpenseListViewModelTest.kt`, using a private fake repository.

## Where to find things
| I want to change... | Go to |
|---|---|
| Colors or theme | `core/Theme.kt` |
| How dependencies are created | `core/AppContainer.kt` |
| The expense model | `domain/Expense.kt` |
| Where data comes from | `data/` (implement `ExpenseRepository`) |
| List screen UI | `feature/list/ExpenseListScreen.kt` |
| User-facing text | `app/src/main/res/values/strings.xml` |
| Library versions | `gradle/libs.versions.toml` |

## Known gaps
- Two state styles: the list ViewModel uses `StateFlow` and a sealed UI state, but `AddExpenseViewModel` uses `LiveData`. New code follows the list style (and the developer does not want LiveData).
- `AddExpenseViewModel` is not used by any screen, and has no test.
- `lifecycle-livedata-ktx` is still a dependency, only because of `AddExpenseViewModel`.
- `ExpenseListScreen` formats amounts with `"%.2f".format(cents / 100.0)` and builds the subtitle from raw enum and date `toString()`. That is not localised and uses floating point for money.
- No `androidTest` folder, so UI tests have not been run or written. The `compose-ui-test` dependencies are declared.
- No lint, ktlint, detekt or formatter config.
- Only the list screen is wired up; there is no navigation.
