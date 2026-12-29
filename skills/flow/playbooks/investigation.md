# Investigation

**An answer that the developer can act on, with proof. The code stays as it is.**

1. **Say the question** in one sentence, and what depends on the answer. If something is broken and should be fixed, use the bug fix playbook.
2. **Say what would settle it:** a line of code, the git history, a test, a log or a measurement. Look for that, not for everything around it.
3. **Read the way it runs,** from the screen, link or worker that starts it to the data and back. If the project is open and synced in Android Studio, use `android studio find-declaration` and `find-usages` (see [android-cli.md](../../testing/references/android-cli.md), passing `--project=<name>` if several are open) to trace across modules. When the question covers several areas that don't touch, give each one to a worker, at the same time.
4. **Run something when reading leaves a doubt.** Write a small test that calls the real code, or inspect and drive the running app with [android-cli.md](../../testing/references/android-cli.md). Timing, old data and the release build can rarely be settled by reading.
5. **Try to prove yourself wrong.** Look for the one case where your answer doesn't hold, and check it.
6. **Leave no trace.** Take back every test and log line, and see with `git status` that nothing is left. If a test is worth keeping, offer it.

**Reply:** the answer first, in one or two sentences. Then the proof: `file:line`, or the command and its output. Mark what you ran, what you read, and what is a guess. Say what you could not settle and what would settle it. If something should change, name the playbook for it and stop.
