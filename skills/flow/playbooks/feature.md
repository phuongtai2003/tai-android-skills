# Feature

**You own the design and the way from idea to proof. Workers build and check. The developer owns the decisions.** `docs/features/<feature>/` holds what the next session needs: the requirements, the design, the parts and the plan. Screenshots go into its `evidence/` folder, and reports into the chat and the pull request.

1. **Find the starting point:** the first line that fits. If the project has no `.claude/rules/conventions.md`, ask whether to run `explore` first.

   | What you find | Start with |
   |---|---|
   | No `requirements.md` and no plan | requirements |
   | Requirements are still `Draft` | clarification |
   | No plan, or it misses a criterion | design or splitting if still needed, else planning |
   | The plan is not `Approved` | the developer's review of the plan |
   | Steps without a tick | implementation |
   | Under "Checks", an open line, or one with a commit older than the code | review if the change is risky, then testing, then security testing |
   | Everything ticked, and the developer says it is merged | step 7 |

   A step that only waits for a device doesn't count as open.
2. **Run the phases in order,** and go on to the next without waiting.
   - **Yours:** requirements, clarification, design, splitting, and planning without `plan`. Load the skill of each one instead of working from memory.
   - **A worker's:** planning with `plan`, implementation, review, testing, security testing, and `approver` at the end with `approve`. Name the skill in the brief instead of loading it yourself, and check what comes back before the next phase, as in [delegating.md](../references/delegating.md).

   Each slow check runs once: tests of the changed module while building, all tests and the device in testing, the release build in security testing.
3. **Skip what isn't needed,** and say so in one line:
   - requirements, when the change is small and clear. Then its criteria are in the plan, and there is one file to read
   - clarification, when the change is small and nothing important is open
   - design, when nothing about the look is left to decide
   - splitting, when it fits in one PR. After a split, mention that `orchestrator` can turn the parts into tickets
   - review, when the change is not risky, or the developer says to skip it. Risky is stored data, money, sign-in, background work, or shared code
   - security testing, when only texts or looks changed

   Never skip planning, implementation or testing, however small the change is. Workers start fresh and read the files, so a plan in the chat is not enough. For a small change, 300 words will do.
4. **Stop for the developer** when there are open questions, when the plan is ready (set it to `Approved` yourself after their yes), when the plan turns out to be wrong in a big way, and when a part of a split feature is ready. "Go with your recommendation" answers your questions. It doesn't approve a plan that the developer has not seen yet, so still show it and wait.
5. **Keep "Checks" in the plan true.** When a report comes back and you have checked it, write its verdict, the date and the commit there, and add a step "Fix: ..." for each problem. Send the fix to the worker that built it. Then run that phase, and testing, again for what changed.
6. **Go on without a device.** "Not ready" only because there was no device is not a failure. Run security testing anyway.
7. **Close a finished feature.** When the developer says that it is merged, offer to replace its folder with an entry in `docs/history.md`: two or three lines with what the user got and what a later change must know, the date, and the commit that still has the files. A rule that new code must follow goes to `conventions.md`. Delete the folder only after a yes, and only when `git status` and `git log` show that git has all of it.

**Reply:** the text for the pull request: the verdicts first, then every criterion that is not a PASS, every open problem, and why. Then what was built, and which phases were skipped.
