# What has been tried

All runs used the sample app in [scenarios/](../../scenarios/README.md), without a device unless it says so.

## Version 0.8.0

This version uses the Android CLI when it is installed. Run with Sonnet as `claude -p`, with Android CLI 1.1:

| Demo | What happened |
|---|---|
| [28](../../scenarios/28-lead-delegates.md) lead and workers, without a device | The plan asked for `ui-tooling`. The builder, the tester and the lead opened the previews. 3 of 4 criteria are a PASS, seen in a preview. With version 0.7.0 it was none of 4. The last one needs a device, and the report says so |
| [13](../../scenarios/13-testing.md) testing, on an emulator | All 19 criteria in about 5 minutes: 16 PASS, 3 INCONCLUSIVE. It opened its screenshots, and found that 2 of the 8 UI tests have a mistake. It tapped with `adb`, because our test setup had blocked a command of the Android CLI |
| 13 again, four criteria | It tapped by text with the Android CLI and read the layout after each tap. A phone was connected too, and no command went to it |

What we learned about the Android CLI by trying it:

- A preview that fails to render still writes an image. The exit code is 1.
- A tap on a disabled button is reported as a success.
- `android emulator create` failed with a network error while it downloaded a system image. `avdmanager` with an image that was already there worked.

## Version 0.7.0

This version makes your session the lead and gives the work to workers. Run with Sonnet as `claude -p`, once each, except where a run went wrong and was repeated:

| Demo | What happened |
|---|---|
| [22](../../scenarios/22-flow.md) feature with money | The lead planned, then four workers built, reviewed, tested and checked security. The review ran with high effort, and the last two ran at the same time. About 6 minutes. The lead changed no file in `app/` |
| [25](../../scenarios/25-bug-fix.md) bug fix | A failing test first and the right cause. The fix was one line, so the lead made it without a worker. 33 tests pass |
| [26](../../scenarios/26-refactoring.md) refactoring | One worker ran 6 new tests on the old code, made the change, and ran them again. The lead changed only documents |
| [27](../../scenarios/27-review.md) review, called directly | Found the planted problem with a failing test, in the session itself and without a worker |
| [28](../../scenarios/28-lead-delegates.md) lead and workers | Stopped for approval, then one worker built and another tested. The lead wrote only the requirements and the plan |
| [29](../../scenarios/29-investigation.md) investigation | The right answer, proven with a test across midnight. The test was removed again, and the project was unchanged |

What we changed because a run went wrong:

- `flow` never said at the start what it would do, and told us only after planning that `plan=opus` had no effect. It now writes that first, and asks when you name another model for planning.
- With "go with your recommendation for every question", it approved its own plan. That answer no longer counts as approval.
- In demo 22 the lead went on without opening the report of the review. The rule is now clearer, but we have not run it again since.

We did not compare the time with version 0.6.0.

## Version 0.6.0

Run in live sessions with Sonnet, with the short version of the skills:

| Demo | What happened |
|---|---|
| [11](../../scenarios/11-planning.md) planning | A plan of 18 KB that covers every criterion, names no file that doesn't exist, and waits for approval |
| [14](../../scenarios/14-testing-finds-a-bug.md) testing | Found the bug and its cause. No criterion with a failing test was a PASS |
| [16](../../scenarios/16-requirements-changing.md) changed requirement | Changed only what it touches, and marked the two old decisions as overruled |
| [21](../../scenarios/21-plain-requests.md) plain requests | 15 of 15 did the right thing, with one line in the preferences that points to `flow` |
| [24](../../scenarios/24-security-testing.md) security testing | Named all three planted problems in every run. In one of the last two runs it still called the open receiver old, which is wrong |
| [25](../../scenarios/25-bug-fix.md) bug fix | A failing test first, the right cause, a fix of one line, all tests and lint pass |
| [26](../../scenarios/26-refactoring.md) refactoring | Tests on the old code first, then the change, then the same tests again |
| [27](../../scenarios/27-review.md) review | Found that a harmless looking change breaks the CSV file, with a failing test, and changed no app code |
| A statistics screen with many parts | The plan put its files into `filter/`, `chart/` and `breakdown/`, and the build followed it. 23 tests pass |

### Is it faster?

Not on the sample app. We let version 0.5.0 and 0.6.0 build the same approved plan (demo [12](../../scenarios/12-implementation.md)) at the same time, without a device:

| Step | 0.5.0 | 0.6.0 |
|---|---|---|
| Building | 20.6 min | 19.0 min |
| Review | none | 8.9 min |
| Fixing what the review found | none | 2.0 min |
| Testing and security testing, at the same time | 3.7 min | 4.8 min |
| **Whole run** | **25.6 min** | **37.8 min** |

The review is what makes it longer. It found a crash when reading the expenses fails. Version 0.5.0 has the same mistake in its code, and its reports said that there were no bugs. Two more reviews of that code took 5 to 6 minutes each and found three other bugs, each with a failing test.

We also tried a review with at most five suspicions. It was not faster, so we left it out.

Builds took 1 to 3 minutes in total here, so running them less often saves almost nothing. In a project with slow builds it should save more, but nobody has measured that yet.

What we changed because a run went wrong:

- Refactoring wrote its tests after the change. It now has to run them on the old code first.
- Testing passed criteria whose tests failed. A failing test now rules out a PASS.
- Security testing skipped a problem as "old", and that wasn't even true. Every problem now counts, whoever added it.
- `flow` kept its plan in the chat. Requirements and a plan are now always written to files.
- Testing used two emulators of another session. It now asks before it uses a device that it did not start.

## Before that

Agents that followed the skill files, with an older layout and mostly the same instructions, covered:

- a CSV export feature from idea to test report, a small change, a changed requirement, and a bug that testing had to find
- a small feature taken through `flow`, with Opus planning and Sonnet building
- security testing on two copies of the export feature. It found all three problems that we had planted in one, and reported none in the other. After the fixes, a second check came back clean

## Not tried yet

- Designing from a Figma file
- Recording videos on a device or emulator
- `android docs` in requirements/planning/security testing, and `android analyze` in review/refactoring/security testing, as part of a live run. We only tried the commands by hand
- `android preview render --component-tree` / `--daemon`, `android studio` (`analyze-file`, `find-usages`, `find-declaration`, `version-lookup`), `android describe`, `android info`, `android device remote`, `android skills find`, and `android screen capture --annotate` + `resolve` in a live run
- The Android CLI with previews in a project with several modules or with Kotlin Multiplatform
- A big feature with several pull requests in a project with slow builds, so whether the new rules about slow checks really save time
- Workers on another model than the lead. In demo 22 we named Sonnet for building, but the lead was Sonnet too
- A plan with work packages, several builders, or a `contract.md` for a server
- A worker that stops with a question for the developer
- The rule about asking before using a device
- The path in `explore` that turns a repeated mistake into a check
- The `Models:` line in the preferences
