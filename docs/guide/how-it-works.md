# How it works

## Who does what

`flow` makes your session the lead. It writes the requirements and the plan, asks you what only you can answer, and gives the rest to workers. A worker starts empty, gets a brief, does one piece of work and hands back a short report. The lead checks the result before it tells you anything.

- **The lead stays clear.** Build logs stay with the worker.
- **Fresh eyes.** Whoever wrote the code never reviews or tests it.
- **Cheaper building.** Workers can use another [model](models.md).

If you call a skill yourself, like `/android-sdlc:testing`, your session does the work without a worker, unless you name a model or it would review its own code.

## The files

```
your-android-project/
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

- **Criteria have numbers,** `AC-1`, `AC-2` and so on. The plan, the tests and the reports use the same ones.
- **You can stop after any phase** and go on tomorrow. The plan has the steps with their ticks, and "Checks" with what was reviewed and tested.
- **Two gates only you can open:** requirements become `Clarified`, and a plan becomes `Approved`.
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
| Big feature | the same with splitting, then planning to security testing for each part |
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
- **Review** asks "what did nobody think of?": updates from an old version, other code that uses what you changed, timing, unusual values and the release build. A problem counts only with a failing test or a walk through the code.
- **Security testing** looks for the common mistakes: secrets, private data in logs, unsafe storage, open screens and files, unchecked input, and libraries with known problems. The groups follow [OWASP MASVS](https://mas.owasp.org/MASVS/). It is not a penetration test.

## When a rule isn't enough

If Claude makes the same mistake again, tell `explore`:

```text
/android-sdlc:explore I keep correcting hard-coded strings in Composables. Make it stop.
```

It looks for something that stops the mistake: code that makes it impossible, a lint rule, a failing test, and a written rule only as the last choice.
