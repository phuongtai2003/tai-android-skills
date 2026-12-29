# Principles

For the lead and every worker. `preferences.md` and `conventions.md` win when they disagree with this file.

1. **The smallest change that solves all of it.** Look for something to reuse or remove before you add. Build nothing "for later".
2. **Data first.** Name the types before the logic, so that an impossible combination can't be written: sealed types for states, own types for ids and amounts.
3. **One owner, one way.** Each piece of state has one owner, and each task has one way to do it. Move the callers, then delete the old way.
4. **Check at the border, trust inside.** Data from a server, a user, a file or another app is checked and turned into your own types where it comes in.
5. **The cause, not the symptom.** Fix the first place that went wrong. No `!!`, empty `catch` or `delay()` that only makes a failure disappear.
6. **Timing is part of being correct.** Think of rotation, app kill, cancel, a double tap, and who owns each coroutine.
7. **Test what the code's users can see,** not how it works inside. Prefer fakes to mocks.
8. **Small steps, each with a check.** Don't start the next one on top of something unproven.
9. **Proof, not belief.** "It compiles" is not proof, and a check that didn't run is "not run".
10. **Explain every number.** Say how you measured it. "Faster" needs a before and an after.
11. **Money and private data.** Amounts are whole cents or `BigDecimal`, never `Float` or `Double`. No private data in logs, analytics or test files.

When two of them disagree, the earlier one wins. Number 11 always wins.
