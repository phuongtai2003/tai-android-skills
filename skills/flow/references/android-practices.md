# Android practices

For the lead: the default answer to a technical question from a worker, and for the plan. Checked against developer.android.com in December 2026. `preferences.md`, `conventions.md` and the approved plan win. Don't change working code only to match this file.

| Question | Answer |
|---|---|
| **Structure** | |
| Who may read a database, DataStore or API? | Only a repository, even with a single source. Screens and ViewModels ask the repository |
| Do we need a use case? | Only for logic that several ViewModels share, or that makes one ViewModel hard to read |
| A new module? | Only when the plan says so. It should expose as little as possible |
| Hilt or by hand? | What the project has. For a new app, Hilt once it has several ViewModels or uses WorkManager |
| **State** | |
| How does a screen get its state? | One `StateFlow` called `uiState`, made with `stateIn(viewModelScope, WhileSubscribed(5_000), ...)`, read with `collectAsStateWithLifecycle()` |
| How do I send a one-time event to the UI? | Don't use a `Channel` or `SharedFlow`, because it can get lost. Put it into the state, and let the UI report when it was shown |
| What survives rotation and app kill? | Rotation: the ViewModel. App kill: `rememberSaveable` for UI details, `SavedStateHandle` for small input or an id. Everything else is saved on disk and loaded again |
| `Context` in a ViewModel? | No, and no `AndroidViewModel`. Move that work to the data layer or the UI |
| **Coroutines** | |
| Which dispatcher, and where? | The class that does the slow work switches with `withContext`, so callers can be on the main thread. Pass the dispatcher in |
| Who starts the coroutine? | The ViewModel. Lower layers offer `suspend` functions and `Flow` |
| The work must finish after the user leaves the screen | An app-wide scope that is passed in, never `GlobalScope`. If it must survive app kill, WorkManager |
| What do I catch? | The exact type, such as `IOException`. Never swallow `CancellationException` |
| **Work in the background** | |
| Which API? | Can wait: WorkManager. Large transfer that the user started: a user-initiated data transfer job. Short and urgent: a `shortService`, up to three minutes. Something the user notices all the time, like tracking a run: a foreground service of the right type |
| **Data** | |
| Settings | DataStore, one instance for each file |
| Tokens and secrets | DataStore, encrypted with Tink and a key from the Keystore. `EncryptedSharedPreferences` is deprecated |
| Changing a Room table | A migration with a test (`MigrationTestHelper`) and exported schemas. Never a destructive fallback for user data |
| Room 2 or 3? | What the project has. For a new database, Room 3 (`androidx.room3`, KSP and coroutines only). Moving an old one is its own task |
| **UI** | |
| Navigation in a new Compose app | One activity and Navigation 3. An existing app keeps what it has |
| A list is slow or recomposes too much | Measure a release build first. Then `key` in lazy lists, read state as late as possible, and `derivedStateOf` (or `computedStateOf` from Compose 1.13) for a simple answer from state that changes often. Don't make a new list or object on every update |
| Can I lock the orientation? | Not on large screens: from target 37 the system ignores it. Lay out by window size |
| Content is under the system bars | Edge-to-edge is enforced from target 35. Use the insets of `Scaffold`, don't switch it off |
| Photos from the user | The photo picker, which needs no permission |
| When do I ask for a permission? | When the user starts what needs it, and the rest of the app works after a no |
| **Build and tests** | |
| It works in debug and crashes in release | R8. Keep only what is reached by reflection, with the narrowest rule |
| Fake or mock? | A fake. For a `StateFlow`, check its `value` |
| Which level of test? | The cheapest that proves it: unit, then a preview or Robolectric, then a device |

Not in here, or it depends on a version: `android docs search "<words>"`, as in [android-cli.md](../../testing/references/android-cli.md), or developer.android.com. Money, private data and data shapes are in [principles.md](principles.md), and security in [checks.md](../../security-testing/references/checks.md).
