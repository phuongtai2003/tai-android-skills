# Feature

**You own the design and the way from idea to proof. Workers build and check. The developer owns the decisions.** Every phase leaves its files in `docs/features/<feature>/`.

1. **Find the starting point:** the first line that fits. If the project has no `.claude/rules/conventions.md`, ask whether to run `explore` first.

   | What you find | Start with |
   |---|---|
   | No `requirements.md` | requirements |
   | Requirements are still `Draft` | clarification |
   | No plan, or it misses a criterion | design or splitting if still needed, else planning |
   | The plan is not `Approved` | the developer's review of the plan |
   | Steps without a tick, or a report with problems to fix | implementation |
   | A risky change without a review, or with one older than the code | review |
   | No test report, or one older than the code | testing |
   | No security report, or one older than the code | security testing |

   A step that only waits for a device doesn't count as open.
2. **Run the phases in order,** and go on to the next without waiting.
   - **Yours:** requirements, clarification, design, splitting, planning. Load the skill of each one instead of working from memory.
   - **A worker's:** implementation, review, testing, security testing. Name the skill in the brief instead of loading it yourself, and check what comes back before the next phase, as in [delegating.md](../references/delegating.md).

   Each slow check runs once: tests of the changed module while building, all tests and the device in testing, the release build in security testing.
3. **Skip what isn't needed,** and say so in one line:
   - clarification, when the change is small and nothing important is open
   - design, when nothing about the look is left to decide
   - splitting, when it fits in one PR
   - review, when the change is not risky, or the developer says to skip it. Risky is stored data, money, sign-in, background work, or shared code
   - security testing, when only texts or looks changed

   Never skip requirements, planning, implementation or testing, however small the change is. Workers start fresh and read the files, so a plan in the chat is not enough. For a small change, a few lines in each file will do.
4. **Stop for the developer** when there are open questions, when the plan is ready (set it to `Approved` yourself after their yes), when the plan turns out to be wrong in a big way, and when a part of a split feature is ready. "Go with your recommendation" answers your questions. It doesn't approve a plan that the developer has not seen yet, so still show it and wait.
5. **Fix and check again.** When a phase finds something that must be fixed, send it back to the worker that built it. Then run that phase, and testing, again for what changed.
6. **Go on without a device.** "Not ready" only because there was no device is not a failure. Run security testing anyway.

**Reply:** the verdicts first. Then every criterion that is not a PASS, every open problem, and why. Then what was built, the files worth reading, and which phases were skipped.
