# Delegating

The lead designs, briefs and checks. A worker does one piece of work, reports, and is gone. There is one agent for every job, `android-sdlc:worker`. The skill in its brief makes it a builder, a reviewer or a tester.

| Work | Skill in the brief | Check when it is back |
|---|---|---|
| Planning, only with `plan` | `android-sdlc:planning` | Every file it names exists or is marked as new, every criterion has a test case, and the design follows the project's rules. Correct it before the developer sees it |
| Building, bug fix, refactoring | `android-sdlc:implementation` | The changed files against the plan, the numbers in `build/test-results/`, and the diff. Read the risky parts line by line: stored data, security, money, deletes, and what differs from the plan. Run the unit tests yourself only when testing doesn't come next |
| Review | `android-sdlc:review` | Run the test behind each problem and read its line. Drop what doesn't hold, and say how many. Only tests may have changed |
| Testing | `android-sdlc:testing` | The numbers against `build/test-results/`, every screenshot behind a PASS, and the code behind every FAIL. Don't run the tests again |
| Security testing | `android-sdlc:security-testing` | The code behind every problem and every PASS that matters |
| Last check before the merge | `android-sdlc:approver` | The code behind every major problem, and that its commit is still the newest one. Then act on the verdict yourself |
| Reading a lot of code | none | The places it names. It must not change anything |

**Do it yourself** when the edit is a few lines in one file and you know them already. Then the brief would take longer than the work. Never review or test your own code: whoever wrote it doesn't see its mistakes.

## The brief

A worker starts without this conversation. What the brief leaves out, it has to find again, and that is what makes a worker slow.

```
Goal:         the result in one or two lines, and the developer's own words
Skill:        the skill to load
Read first:   full paths: the project's preferences.md and conventions.md, principles.md,
              requirements.md, the plan or playbook, the feature to copy
Project:      its folder, and the branch to compare with
Yours:        the steps or work packages, and the files it may change
Data shape:   the types and who owns them, or the heading in the plan
Keep:         what must not change
Done when:    what can be checked
Run:          the exact commands
```

- **Give paths, not retold files.** What the plan says already needs only its heading.
- **Add no checks that the plan doesn't name.** Every one costs minutes.
- **Don't tell a reviewer what you expect to find.**

## Rules

1. **One worker for each phase and each codebase.** All Android work packages go to the same builder. Only when the plan has more than three pull requests, take one for every two or three of them.
2. **At the same time** run only what can't get in each other's way: testing and security testing, because neither changes code, or work packages in different codebases whose contract is settled. They must not share a device: without a second one, the security tester works without.
3. **Agents:** a Claude model (`haiku`, `sonnet`, `opus`, `fable`) is the model of an `android-sdlc:worker`. An agent of another provider is started as in [other-agents.md](other-agents.md). Without a choice, the worker runs on the model of this session. If a chosen one is not available, ask. Don't quietly use another.
4. **Effort:** `high` for planning, review, security testing and the approver, because they decide or judge. `medium` for building and testing. What the developer wrote after `@` (`low`, `medium`, `high`, `xhigh`, `max`) wins, only for that phase. Set it for every worker: as `effort` when you start an `android-sdlc:worker`, or with `--effort`. If an agent doesn't have it, take the next lower one and say so.
5. **Wait for it, and answer its questions,** as below. It can't talk to the developer and must not guess. Send the answer to the same worker.
6. **What it says is a claim.** Open the diff, or the proof behind its report, before you start the next worker. Tell the developer what you checked yourself and what you only heard.
7. **Send mistakes back to the same worker.** It still knows the code. A review, a test or an approval always gets a new one.

## When a worker asks

**A technical question is yours.** Take the first of these that has the answer:

1. `preferences.md`, `conventions.md`, the plan
2. the closest code in the project
3. [android-practices.md](android-practices.md)
4. the official documentation, or one short experiment

Answer with the decision, the reason in one line, and where it comes from. If you are guessing, say so. If the answer changes the plan, correct the plan first.

**The developer's are:** what the app should do, a new library, more risk, and anything beyond the approved plan. Ask them with your recommendation, and let the worker go on with what doesn't depend on it.

If the same question comes twice, offer to add the answer to `conventions.md`.
