# Scenarios

Thirty-three small demos of the skills, all on the same sample app. Each one starts from its own ready-made copy, so you can show them in any order and nothing has to go right first.

| # | Skill | Setup |
|---|---|---|
| [01](01-explore.md) | explore | baseline |
| [02](02-explore-adding-a-preference.md) | explore, adding one preference | 01 |
| [03](03-requirements.md) | requirements | 01 |
| [04](04-requirements-not-possible.md) | requirements, an idea that can't work as asked | 01 |
| [05](05-clarification.md) | clarification | 03 |
| [06](06-design-from-a-conversation.md) | design, from a conversation | 05 |
| [07](07-design-from-a-screenshot.md) | design, from a screenshot | 05, then 07-setup |
| [08](08-design-from-figma.md) | design, from your own Figma file | 05 |
| [09](09-splitting-a-big-feature.md) | splitting, a big feature | 01, then 09-setup |
| [10](10-splitting-not-needed.md) | splitting, a feature that needs no split | 01, then 10-setup |
| [11](11-planning.md) | planning | 06 |
| [12](12-implementation.md) | implementation | 11 |
| [13](13-testing.md) | testing | 12 |
| [14](14-testing-finds-a-bug.md) | testing, finding a bug | 12, then 14-setup |
| [15](15-implementation-after-a-failed-test.md) | implementation, fixing what testing found | 14 |
| [16](16-requirements-changing.md) | requirements, changing a requirement | 12 |
| [17](17-planning-update-and-resume.md) | planning update, implementation resume | 16 |
| [18](18-planning-one-part.md) | planning, one part of a split feature | 09 |
| [19](19-small-change.md) | requirements → planning → implementation → testing | 01 |
| [20](20-explore-refreshing.md) | explore, refreshing its files | 01, then 20-setup |
| [21](21-plain-requests.md) | which skill a plain request loads | 12, then 21-setup |
| [22](22-flow.md) | flow, with a model for planning and one for building | 01 |
| [23](23-choosing-a-model.md) | implementation and testing, on a model you choose | 14 |
| [24](24-security-testing.md) | security testing, finding problems | 12, then 24-setup |
| [25](25-bug-fix.md) | flow, fixing a bug | 12, then 25-setup |
| [26](26-refactoring.md) | flow, refactoring | 01 |
| [27](27-review.md) | review, a small change that breaks something else | 12, then 27-setup |
| [28](28-lead-delegates.md) | flow, the lead gives the work to workers | 01 |
| [29](29-investigation.md) | flow, a question that needs proof | 12 |
| [30](30-orchestrator.md) | orchestrator, a big feature becomes tickets | 01, then 09-setup |
| [31](31-worker-questions.md) | flow, the lead answers a worker's questions | 01 |
| [32](32-approver.md) | approver, stopping a change with major problems | 12, then 24-setup |
| [33](33-several-providers.md) | flow, with agents of several providers | 01 |

**Setup** is where the scenario starts. "03" means the project looks as it did at the end of scenario 03. "baseline" is the untouched sample app. "09-setup" is something extra that we add, such as a second feature or a bug.

## Run a scenario

1. Get the project ready. This makes a fresh copy in `~/android-sdlc-demo/05`:
   ```bash
   scenarios/setup.sh 05
   ```
2. Run the two commands that the script prints. They open Claude Code in that copy, with the skills loaded.
3. Follow the scenario file: what to say, what to answer, and what to check.

To start again, add `--fresh`. That throws away the copy, including anything you did in it:

```bash
scenarios/setup.sh 05 --fresh
```

Every copy is its own git repository, and the starting point is committed. So after a scenario, `git status` and `git diff` show exactly what the skill did.

## Which ones to show

| You have | Show |
|---|---|
| 5 minutes | 19, the whole life cycle on a small change |
| 10 minutes | 22, the same with a single command |
| 15 minutes | 01, 03, 05, 11, then 14 |
| Doubters in the room | 04 says no, 10 skips a phase, 14 finds a bug, 24 finds security problems, 32 stops a merge, 27 breaks a change that passes all tests |
| A team that already has a product | 02, 16, 17, 20, 25, 26 |

## The sample app

"Expenses" is a small Compose app with one screen: a list of expenses. It has a ViewModel, a repository, a hand-written container for dependencies, and three unit tests. Some things are wrong on purpose, for example one class that still uses `LiveData`.

You need Claude Code, git, JDK 17 or newer, and the Android SDK with platform 37.1. Without an emulator or a phone everything still works, but the testing scenarios can't take screenshots.

## Good to know

- **Your result will differ in the details.** Claude writes new text each time. The checks in each file are what should hold every time.
- **The starting points are real.** They were saved from actual runs of the skills, then cleaned of paths from our computer. The setups for 09 (also used by 30), 10, 14, 20, 21, 24, 25 and 27 were written by hand, and so was the open step in the plan of 15. The plans are from before version 0.10.0, so they are longer than what you get now.
- **What we have run.** All scenarios except 08, without a device, and 13 also on an emulator. 08 needs a Figma file. [What has been tried](../docs/guide/what-has-been-tried.md) says more.

## Folders

```
scenarios/
├── NN-name.md       one file per scenario
├── setup.sh         makes the copy for a scenario
├── sample-app/      the untouched app
└── states/          what each step adds, one folder per scenario or setup
```

If you change a skill so much that its files look different, run the scenario again and copy the new files into `states/NN/`.
