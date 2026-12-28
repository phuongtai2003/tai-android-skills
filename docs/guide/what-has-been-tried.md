# What has been tried

All runs used the sample app in [scenarios/](../../scenarios/README.md), without a device unless it says so.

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
- Recording screenshots and videos on a device or emulator, and with it the app map
- A big feature with several pull requests in a project with slow builds, so whether the new rules about slow checks really save time
- `plan=<model>` together with `test=<model>`
- The rule about asking before using a device
- The path in `explore` that turns a repeated mistake into a check
- The `Models:` line in the preferences
