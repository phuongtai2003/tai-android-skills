# Conventions

## Commands
They need JDK 17 or newer. The one inside Android Studio works.
- Build: `./gradlew assembleDebug` (verified)
- Unit tests: `./gradlew testDebugUnitTest` (verified, passes)
- UI tests: `./gradlew connectedDebugAndroidTest` (not verified; there are no tests and no device)
- Lint: `./gradlew lintDebug` (verified; the first run needs a network connection)

## Architecture
- Single module `:app`, root package `com.example.expenses`. Layers are packages: `domain` -> nothing, `data` -> `domain`, `feature/*` -> `domain`, `core` wires things together.
- `feature/*` must not import from `data`. Only `core/AppContainer.kt` and `MainActivity` know the concrete repository.
- Reference feature: `feature/list/` (`ExpenseListViewModel.kt`, `ExpenseListScreen.kt`).

## Code
- Each screen has one package `feature/<name>/` with `XxxViewModel`, `XxxUiState`, `XxxRoute` and `XxxScreen`.
- ViewModel exposes one `StateFlow<XxxUiState>`, where `XxxUiState` is a sealed interface (`Loading`, `Empty`, `Error`, `Content`). Example: `ExpenseListViewModel.kt`.
- Use `stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), initial)` and `.catch { emit(Error) }`. Example: `ExpenseListViewModel.kt`.
- `XxxRoute` collects with `collectAsStateWithLifecycle()` and passes plain state to a stateless `XxxScreen(state)`.
- Dependencies are passed by constructor. Instances come from `AppContainer` (no DI library). Construct ViewModels in `MainActivity` with `viewModel { ... }`.
- Repository interfaces live in `domain`, return `Flow` for reads and use `suspend` for writes.
- Money is `Long` cents (`amountCents`). IDs are value classes (`ExpenseId`).
- User-visible text goes in `strings.xml` with a screen prefix (`list_`, `add_`). Add `Modifier.testTag("<screen>_<element>")` on state roots.
- Theme: wrap UI in `ExpensesTheme` (Material 3, light only).

## Tests
- JUnit 4 + `kotlinx-coroutines-test`, in `app/src/test/java/...` mirroring the main package.
- Use hand-written private fakes inside the test class, not a mocking library. Example: `ExpenseListViewModelTest.kt`.
- ViewModel tests set `Dispatchers.setMain(UnconfinedTestDispatcher())` in `@Before` and reset it in `@After`.
- Test names are sentences in backticks, see `.claude/rules/preferences.md`.

## Avoid
- `LiveData` / `MutableLiveData` in new code. `AddExpenseViewModel.kt` still uses it; do not copy it.
- Floating point for money, and string-formatting raw enums or dates in UI (as `ExpenseListScreen.kt` does today); do not copy that.
