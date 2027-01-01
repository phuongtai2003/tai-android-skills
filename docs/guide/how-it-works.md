# How it works

## Who does what

`flow` makes your session the lead. It writes the requirements and the plan, asks you what only you can answer, and gives the rest to workers. A worker starts empty, gets a brief, does one piece of work and hands back a short report. The lead checks the result before it tells you anything.

- **The lead stays clear.** Build logs stay with the worker.
- **The lead knows Android.** When a worker has a technical question, the lead answers it from your rules, the code, [Android practices](../../skills/flow/references/android-practices.md) and the official documentation. You get only questions about what the app should do.
- **Fresh eyes.** Whoever wrote the code never reviews or tests it.
- **Your choice for each phase.** Workers can use another model, or an [agent of another provider](models.md).

If you call a skill yourself, like `/android-sdlc:testing`, your session does the work without a worker, unless you name a model or it would review its own code.

## A project with tickets

`orchestrator` sits above `flow`. `flow` leads one piece of work, and `orchestrator` decides which piece comes next.

1. It clears up the requirements, cuts the feature into parts, and shows you the parts and the tickets. **Nothing is created before you say yes.**
2. It creates one ticket for each part, with its criteria and what it waits for, and a parent ticket for the feature.
3. It takes the tickets in order, each one from its plan to a tested change. While one waits for you, it goes on with the next that can.

You hear from it when it has a question that only you can answer, a plan to approve, a change that you have to merge, something that can't be undone, or when it is stuck. Everything else is there when you ask: `/android-sdlc:orchestrator status`.

The first time, it asks how far it may go, and saves that in `CLAUDE.local.md`, for you only:

| Setting | Values | Without an answer |
|---|---|---|
| `tickets` | `github` (needs `gh`), another connected tracker such as `jira` or `linear`, or `none`: `parts.md` is the board | `none` |
| `git` | `pr`: a branch and a pull request for each ticket. `branch`: only local. `none`: you do it | `none` |
| `plans` | `ask`: you approve every plan. `safe`: it approves plans without risk, new libraries or migrations | `ask` |

## The approver

Before a change goes into the main branch, `approver` reads all of it with fresh eyes and rates its risk. The risk decides the verdict:

| Risk | Verdict | For example |
|---|---|---|
| High | **Reject.** It goes back to the builder | A crash, lost data, a security problem, something that nobody agreed on, weaker tests, a failed check |
| Medium | **Approve, don't merge.** You merge | No major problem, but it touches stored data, money, sign-in, background work, shared code, new libraries, CI, or it comes from someone else |
| Low | **Merge** | Texts, looks, tests, or logic inside one feature that its tests cover |

You can also call it yourself: `/android-sdlc:approver 42`.

How far it goes is your choice in each project. Tell it, or `orchestrator`, and it saves a line in `CLAUDE.local.md`:

| Line | What it does on GitHub |
|---|---|
| `Approver: report` | Nothing, it only tells you the verdict. This is what you get without a line |
| `Approver: approve` | Rejects and approves. You merge |
| `Approver: merge` | All three: it also merges what has a low risk |

- **GitHub lets nobody approve their own pull request.** When Claude uses your account, it can only comment on what it built. If your repository needs an approval, use a second account or person.
- **The line is not in git on purpose.** Otherwise a pull request could give itself the permission.

## The files

```
your-android-project/
├── AGENTS.md                 what the app is and where the rules are, for agents of every provider
├── CLAUDE.md                 imports AGENTS.md
├── .claude/rules/
│   ├── conventions.md        how this project writes code
│   └── preferences.md        what you want; wins over everything else
└── docs/
    ├── project-overview.md   for newcomers
    ├── app-map.md            how to reach what is hard to find in the running app
    ├── history.md            a few lines for each finished feature
    └── features/<feature>/   only while you work on it
        ├── requirements.md   not for a small change: then the plan has the criteria
        ├── design.md         optional
        ├── parts.md          optional
        ├── plan.md           or plan-part-1.md, plan-part-2.md, ...
        └── evidence/         screenshots and videos, not for git
```

- **Rules are written once,** in `.claude/rules/`. Claude Code loads that folder by itself. Codex and Gemini load only `AGENTS.md`, which sends them there. If your project already has an `AGENTS.md` or `CLAUDE.md`, `explore` keeps every line and adds only the pointers.
- **Criteria have numbers,** `AC-1`, `AC-2` and so on. The plan, the tests and the reports use the same ones.
- **You can stop after any phase** and go on tomorrow. The plan has the steps with their ticks, and "Checks" with what was reviewed and tested.
- **Two gates only you can open:** requirements become `Clarified`, and a plan becomes `Approved`. With `plans=safe`, `orchestrator` opens the second one for plans without risk.
- **When a feature is merged,** tell `flow`. It offers to replace the folder with an entry in `history.md`. Git keeps the old files.

## Short documents, fast runs

Long documents cost twice: you have to read them, and so does every worker. So [short-docs.md](../../skills/flow/references/short-docs.md) says what to leave out and sets limits: 2,500 words for requirements and a plan, about 300 for a small change.

**Reports are no files.** Review, testing and security testing answer in the chat, with a text for the pull request. If you want files, tell `explore`: "Write test reports to a file".

**Each check runs once,** and each criterion gets one proof:

| Check | Runs |
|---|---|
| Tests of the module that changed | At each step, while building |
| App build, unit tests and lint of the changed modules | Once, when a builder is done |
| All tests, and the app on a device | Once, in testing |
| Release build and release lint | Once, in security testing |

To be faster still, split big features into parts of two or three pull requests, say "skip the review", and look for rules of your own that ask for full checks.

## Which phases you need

`flow` decides this for you. If you call the skills yourself:

| Size of the work | Phases |
|---|---|
| Small and clear | planning, implementation, testing |
| Normal feature | requirements, clarification, design, planning, implementation, testing, security testing |
| Big feature | the same with splitting, then planning to security testing for each part. `orchestrator` does that with tickets |
| Risky change of any size | the same, plus review before testing |
| Bug, refactoring or a question that needs proof | none of them, use `flow` |
| Typo or one-line fix | none, just ask for it |

Claude often does a plain request without these skills. To change that, say `/android-sdlc:explore From now on, use flow for every feature, bug and refactoring.` With that line, 15 of 15 plain requests in [demo 21](../../scenarios/21-plain-requests.md) loaded the right skill.

## With the Android CLI

If Google's `android` command is installed, the skills use it. Without it they use `adb`, and everything else stays the same.

| Phase | What it adds |
|---|---|
| explore | Inspects the SDK path and installed packages (`info`, `sdk list`) and maps modules, variants and artifact paths (`describe`) |
| requirements, planning | Looks up Android APIs in the current official documentation (`docs`), checks current library versions (`studio version-lookup`), and searches for matching official topic skills (`skills find`) |
| implementation | Runs fast file-level compiler/lint checks when Android Studio is open (`studio analyze-file`), and renders Compose previews with `--component-tree` and `--daemon` |
| review, refactoring, investigation | Finds semantic callers and declarations across Kotlin, Java and XML when the project is open and synced in Android Studio (`studio find-usages`, `find-declaration`), and checks R8 optimization on release artifacts (`analyze`) |
| testing, bug fix | Starts a headless emulator (or remote device), deploys with fast delta install (`install`/`run`), taps by text or annotated screenshots (`input`, `screen capture --annotate` + `resolve`), inspects layouts (`layout --flat`/`--full`), and renders previews with `--component-tree` |
| security testing | Inspects basic metadata, permissions and R8 optimization in `.apk`, `.aab` or `.aar` artifacts (`analyze`), and verifies SDK-level security defaults (`docs`) |

- **A preview can prove how a screen looks,** together with a unit test that the app reaches that state. The report then says "seen in a preview". Taps, scrolling and navigation still need a device.
- **Previews need `androidx.compose.ui:ui-tooling`** in debug builds. If your project doesn't have it, the plan asks you first.
- **The first use downloads a lot:** about 280 MB for previews and 80 MB for the APK check.
- **It sends usage data to Google:** which commands and options run, not your code, paths or names. To turn that off, write `--no-metrics` in the file `~/.androidrc`.

## How new code is organized

Your `conventions.md` always wins. Where it says nothing, two short files do: [organizing files](../../skills/implementation/references/organizing-files.md), so that a big feature gets subfolders, and [clean code](../../skills/implementation/references/clean-code.md). To change that for your project:

```text
/android-sdlc:explore From now on, features with more than about ten files get subfolders.
```

## What the checks look for

- **Testing** asks "does it do what we agreed?".
- **The approver** asks "how bad would it be if this is wrong?". It reads, and doesn't run anything.
- **Review** asks "what did nobody think of?": updates from an old version, other code that uses what you changed, timing, unusual values and the release build. A problem counts only with a failing test or a walk through the code.
- **Security testing** looks for the common mistakes: secrets, private data in logs, unsafe storage, open screens and files, unchecked input, and libraries with known problems. The groups follow [OWASP MASVS](https://mas.owasp.org/MASVS/). It is not a penetration test.

## When a rule isn't enough

If Claude makes the same mistake again, tell `explore`:

```text
/android-sdlc:explore I keep correcting hard-coded strings in Composables. Make it stop.
```

It looks for something that stops the mistake: code that makes it impossible, a lint rule, a failing test, and a written rule only as the last choice.
