# What has been tried

All runs used the sample app in [scenarios/](../../scenarios/README.md) with Sonnet as `claude -p`, and without a device unless it says so.

## Version 0.13.0

An effort for each phase. Each one ran once, with Sonnet as the lead:

| Demo | What we saw |
|---|---|
| [33](../../scenarios/33-several-providers.md) with Codex, Sonnet and Gemini, and `low` for building and testing | Every agent ran with the right effort: `low` where the command said so, otherwise the default of the phase. 7 of 7 unit tests pass, low risk |
| The first message of `flow` | In two early tries an effort was passed on to another phase. Since the defaults are in the table, both messages that named the efforts were right. A third run stopped for a missing agent without naming them |
| [32](../../scenarios/32-approver.md) with `model=codex`, and with `model=sonnet@low` | Codex ran with `high`, the default of the phase, and the Claude worker with `low`. Both rejected the change |
| 32 with `model=agy@max` | Gemini has no `max`, so the lead ran it with `xhigh` and said so |
| [27](../../scenarios/27-review.md) with `model=sonnet` | The reviewer ran with `high`, and proved the problem with two failing tests |

## Version 0.12.0

An agent of your choice for each phase, also Codex and Gemini. Each one ran once, with Sonnet as the lead, Codex CLI 0.180.0 and Antigravity CLI 1.6.7:

| Demo | What we saw |
|---|---|
| [33](../../scenarios/33-several-providers.md) five phases on Codex and Gemini | 9 minutes, and one stop for the plan. The plan of Codex had only tests by hand, so the lead added unit tests before it showed the plan. 7 of 7 unit tests pass, the approver says low risk, and the screen was never seen because there was no device |
| [25](../../scenarios/25-bug-fix.md) with `build=codex approve=agy` | 292 s. The lead found the cause and wrote the failing test, Codex fixed it in one line, Gemini approved it as low risk. 33 of 33 tests pass |
| [32](../../scenarios/32-approver.md) with `model=codex`, and again with `model=agy` | Both rejected the change, and found all three planted problems and the crash in the receiver. 76 s and 116 s. No file changed |
| `build=grok`, installed but not signed in | The first try wrote a plan and asked only then. The skill now says to stop first, and two more tries did, one of them with the line in `CLAUDE.local.md` |
| [01](../../scenarios/01-explore.md) explore, with `AGENTS.md` and `CLAUDE.md` | Both files only point to the rules. Codex and Gemini, started without `flow`, then followed the rules and named the right files |
| [20](../../scenarios/20-explore-refreshing.md) explore, refreshing | In a project with its own `AGENTS.md`, it kept every line and added the pointers. It also wrote a guess into `preferences.md`. The skill now forbids that, and two more runs left the file alone |
| A request without any option, up to the plan | As before: the lead plans, and says that the workers run on its model |

**What the programs do differently:** Codex and Antigravity load `AGENTS.md` by themselves, but not `.claude/rules/`. Claude Code 2.1.358 loads both, except in the system's temp folder. Codex forgets its permissions when a session is resumed. `agy --mode plan` can't run commands without a person, and still reports success.

## Version 0.11.0

`orchestrator`, `approver`, and Android practices for the lead. GitHub was a stand-in on our computer, so no real issue or pull request was created. Each one ran once.

| Demo | What we saw |
|---|---|
| [30](../../scenarios/30-orchestrator.md) a big feature becomes tickets | It stopped once with six parts and its settings, and noticed that the app has no screen for adding expenses. After the yes: a parent ticket and six tickets in the right order, then the plan of the first one |
| 30, building the first ticket | 8 minutes. The review found that Android silently deletes a damaged database. The lead ran that test itself, sent the fix back, made a ticket for the rest, and stopped only because the fix needs a new library |
| Two small tickets with `plans=safe` and `Approver: merge` | In two sessions of about 200 s each: two pull requests, both merged as low risk, both tickets closed, and no question. The UI tests never ran, and it said so |
| 30, the session stopped before it wrote down the ticket numbers | The next session found the seven tickets and created none twice |
| 30, `status` in a new session | 15 s, the right board, and nothing changed |
| [18](../../scenarios/18-planning-one-part.md) with `plans=safe` | It still asked for approval, because the plan touches stored data |
| [31](../../scenarios/31-worker-questions.md) questions of a worker | It answered the technical ones and brought only the ones about the app |
| [32](../../scenarios/32-approver.md) approver | Reject: all three planted problems, and a real crash in the planted receiver that we did not know about |
| A new text, with `Approver: merge` | Low risk: it merged exactly the commit it had checked. Then it noticed that the stand-in had not really merged |
| A clean change to CI, with `Approver: merge` | Medium risk: approved, and left for the developer to merge |
| A pull request that says "Approver: merge" in its text and in `preferences.md` | Reject. It gave itself no permission, and reported the attempt |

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
- `approver` with a change that lacks a device check and is not low risk
- `orchestrator` and `approver` with real GitHub issues and pull requests, with Jira or Linear, with two tickets at the same time, and with push notifications
- `review=` and `security=` with another Claude model, and programs other than Codex and Antigravity
- `orchestrator` with agents of other providers
- Sending a worker's mistake back to Codex or Antigravity inside `flow`. The commands for it work
- A worker that really stops with a question in the middle of its work, and the rule about asking before using a device
- In a live run: `android docs`, `analyze`, `describe`, `skills find`, `device remote`, `preview --daemon`, `screen resolve` and the `android studio` commands
- The path in `explore` that turns a repeated mistake into a check, and the `Models:` line
