# Refactoring

**The structure changes. The behavior does not.** You decide the target and check the result. One worker does steps 4 to 6: brief it as in [delegating.md](../references/delegating.md), and put the path of this file under "Read first".

1. **Say what gets better,** in one sentence. For a folder that grew too flat, take the target from [organizing-files.md](../../implementation/references/organizing-files.md). If you can't name it, say so and don't start.
2. **Find who depends on it:** callers in all modules, tests, and names that are used as text or stored, like saved keys, tables, JSON fields and routes. If the project is open and synced in Android Studio, use `android studio find-usages` (see [android-cli.md](../../testing/references/android-cli.md), passing `--project=<name>` if several are open) alongside grep so overloads, extensions and XML references are not missed. What is stored on phones or known to a server must stay as it is.
3. **Agree on the size.** Over about 400 changed lines, or when it changes how modules depend on each other, write a plan with `planning` and get it approved first.
4. **Pin the behavior, before you touch the code.** Run the tests that cover it. Where there are none, write them and **see them pass on the old code**. A test written after the change only shows what the new code does.
   - **Hard to test, or it needs a new library:** use the library only until the change is done, or ask.
   - **The type itself changes,** like `LiveData` to `StateFlow`: write the test so that only the line that reads the value has to change.
   - **You already changed the code:** put the old version back, run the tests on it, then go on.
   - **It can't be pinned:** ask before you change anything.
5. **Move in small steps.** After each one, the project builds and the pinned tests pass. Move all callers and delete the old way in the same change.
6. **Leave behavior alone.** List the bugs you find instead of fixing them.
7. **Prove that nothing changed.** Look at the worker's test results on the old code and on the new code. Then run all unit tests and lint of the modules it touched. For names used as text, also build the release version and check it with `android analyze --analysis=optimization`.
8. **Look at the diff.** If the code is not easier to read, take it back and say so. If the old pattern is gone, remove it from "Avoid" in `conventions.md`.

**Reply:** what is simpler now, and which tests held the behavior, with their result on the old and on the new code. Say which of them you had to write. Then what you found and left alone, and what you could not check.
