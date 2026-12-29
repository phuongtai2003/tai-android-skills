# Bug fix

**Every line you ship comes from something you saw happen, not from something that might help.** Finding the cause is your work. A worker gets the fix, unless it is tiny.

1. **Say what is wrong:** what the user did, what happened, and what should have happened. If the app does what `requirements.md` says, it is a changed requirement: say so and use the feature playbook.
2. **Make it happen** before you change app code, at the cheapest level that shows it: a unit test, a UI test, a preview, or the running app. For UI or runtime bugs, use [android-cli.md](../../testing/references/android-cli.md) (`preview render`, `install`, `run`, `layout`, `input`, `screen capture`). If you can't, ask for exactly what is missing.
3. **Find the cause.** Write down two to four possible ones and rule them out with a run, a log line or the code, until one explains everything you saw. It is the first place that went wrong, often not the place that crashed.
4. **Look for the same mistake elsewhere.** Fix it in the same feature. List other places for the developer.
5. **Ask first if the fix is not small:** it changes agreed behavior, needs a new library, or touches data stored on phones.
6. **Fix it, test first.** See the test fail for the right reason and keep the line that says so. Then make the smallest change that makes it pass. If that is more than a few lines in one file, brief a worker as in [delegating.md](../references/delegating.md), with the cause, the failing test and the files. Take back everything you tried that didn't matter.
7. **Prove it.** Repeat step 2 (using `android install` or `run` for fast re-checks on a device) and see that the bug is gone, then run all unit tests and lint of the modules you touched.
8. **Keep the documents true.** If no criterion covered this case, add one to `requirements.md`. For risky code, give the change to a new worker with `review`, and if private data was involved, to one with `security-testing`.

**Reply:** what was broken and for whom, the cause with `file:line`, and the fix. Paste the line where the test failed and the line where it passed. Then the same mistake in other places, and what you could not check.
