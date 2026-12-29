# What has been tried

All runs used the sample app in [scenarios/](../../scenarios/README.md) with Sonnet as `claude -p`, and without a device unless it says so.

## Version 0.10.0

Short documents, no report files, and one proof for each criterion. We ran the same request with 0.9.1 and 0.10.0:

| Demo | Time | Words in the documents | Same result? |
|---|---|---|---|
| [03](../../scenarios/03-requirements.md) requirements | 69 s, now 62 s | 1,212, now 613 | Yes, the same blocker and risks |
| [11](../../scenarios/11-planning.md) planning | 132 s, now 80 s | 2,864, now 1,295 | Yes, a test case for all 19 criteria |
| [14](../../scenarios/14-testing-finds-a-bug.md) testing | 447 s, now 101 s | 1,033 in 2 files, now a reply of 320 | It found the planted bug. 0.9.1 also simulated the app without being asked, and so found two UI tests with a mistake |
| [28](../../scenarios/28-lead-delegates.md) small feature | 408 s, now 282 s | 1,159 and a test report, now 440 | Yes, 3 of 4 criteria proven |

Each one ran once, so the times are only a hint. Two first tries went wrong: a plan left out a test because it wanted to be short, and a report had 575 words. The skills now say that a short plan still covers every part of a criterion, and the limit is in the template of the report.

## Earlier versions

| Version | What was new | What we saw |
|---|---|---|
| 0.9 | More commands of the Android CLI | Tried by hand only. `analyze` has no `manifest` category, and `find-usages` misses Kotlin files in a project that isn't synced |
| 0.8 | Previews and tapping with the Android CLI | [28](../../scenarios/28-lead-delegates.md): 3 of 4 criteria proven without a device, before it was none. [13](../../scenarios/13-testing.md) on an emulator: 16 of 19 PASS, and it found two UI tests with a mistake |
| 0.7 | A lead and workers | [22](../../scenarios/22-flow.md), [25](../../scenarios/25-bug-fix.md) to [29](../../scenarios/29-investigation.md) did the right thing. In 22 the lead once went on without checking the review |
| 0.6 | Shorter skills, review, playbooks | [24](../../scenarios/24-security-testing.md) named all three planted problems. [27](../../scenarios/27-review.md) found the change that breaks the CSV file. [21](../../scenarios/21-plain-requests.md): 15 of 15 plain requests did the right thing |

**A review costs time and finds bugs.** With 0.6, a whole feature took 37.8 minutes with a review and 25.6 without. The review found a crash that the version without it reported as "no bugs".

**Rules that came from a run that went wrong:**

- Refactoring runs its new tests on the old code first.
- A criterion with a failing test is never a PASS.
- A security problem counts, whoever added it.
- "Go with your recommendation" doesn't approve a plan.
- Testing asks before it uses a device that it did not start.
- A preview that fails to render still writes an image, so the exit code counts.
- A short plan still has a test case for every part of a criterion.

## Not tried yet

- Designing from a Figma file, and recording videos
- Closing a merged feature with an entry in `docs/history.md`
- Previews in a project with several modules or with Kotlin Multiplatform
- A big feature with several pull requests, work packages or a `contract.md`
- Workers on another model than the lead
- A worker that stops with a question, and the rule about asking before using a device
- In a live run: `android docs`, `analyze`, `describe`, `skills find`, `device remote`, `preview --daemon`, `screen resolve` and the `android studio` commands
- The path in `explore` that turns a repeated mistake into a check, and the `Models:` line
