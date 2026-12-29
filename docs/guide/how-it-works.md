# How it works

## Who does what

`flow` makes your session the lead. It writes the requirements, the design and the plan, asks you what only you can answer, and gives the rest to workers. A worker is a separate conversation that starts empty. It gets a brief, does one piece of work, and hands back a short report. The lead reads the result itself before it tells you anything.

| Why | |
|---|---|
| **The lead stays clear** | Build logs and opened files stay with the worker, so a long feature doesn't fill up your session |
| **Fresh eyes** | Whoever wrote the code never reviews or tests it |
| **Cheaper building** | Workers can use another [model](models.md) than the lead |

Starting empty has a price: a worker has to read again what the lead knows already. So there are few workers with a lot to do each, usually one that builds and one for each check. The brief gives them exact files and commands, and an edit of a few lines the lead makes itself. [delegating.md](../../skills/flow/references/delegating.md) has the brief and the rules, and [principles.md](../../skills/flow/references/principles.md) what lead and workers both follow.

If you call a skill yourself, like `/android-sdlc:testing`, your session does the work without a worker, unless you name a model or it would review its own code.

## What ties the phases together

- **Acceptance criteria.** `requirements` numbers them `AC-1`, `AC-2` and so on. The plan, the tests and the test report all use the same numbers, so you can follow one criterion from idea to evidence.
- **Files, not chat history.** You can close the session after any phase and continue tomorrow, or let a teammate continue.
- **Two gates that only you can open.** Requirements become `Clarified` with your answers, and a plan becomes `Approved` when you say so.

## Files the skills create in your Android project

```
your-android-project/
├── .claude/rules/
│   ├── conventions.md        how this project writes code
│   └── preferences.md        what you want; wins over conventions
└── docs/
    ├── project-overview.md   for newcomers
    ├── app-map.md            how to reach and check each feature in the running app
    └── features/<feature>/
        ├── requirements.md
        ├── design.md         optional
        ├── parts.md          optional
        ├── plan.md           or plan-part-1.md, plan-part-2.md, ...
        ├── contract.md       only when the app needs something new from a server
        ├── review.md         optional
        ├── test-report.md    or test-report-part-1.md, ...
        ├── security-report.md  or security-report-part-1.md, ...
        └── evidence/         screenshots, videos, logs
```

A bug fix, a refactoring or an investigation leaves no files of its own. You get the change, its tests, and a report in the chat.

## You don't always need every phase

`flow` decides this for you. If you call the skills yourself:

| Size of the work | Phases |
|---|---|
| Small change, no new UI | requirements, planning, implementation, testing, and security testing if it touches data, network or other apps |
| Normal feature | requirements, clarification, design, planning, implementation, testing, security testing |
| Big feature | all of them, then planning to security testing again for each part |
| Risky change of any size | the same, plus review before testing |
| Bug, refactoring or a question that needs proof | none of them, use the playbook in `flow` |
| Typo or one-line fix | none, just ask for it |

## Where the time goes

In a long run, most of the time goes to builds and tests, not to writing code. In one real session of almost six hours, the builders worked for 218 minutes, and about 160 of those went to running commands and waiting for them. About 80 minutes were checks of the whole project, repeated for almost every pull request. So each slow check now has one place:

| Check | Runs |
|---|---|
| Tests of the module that changed | At each step, while building |
| App build, unit tests and lint of the changed modules | Once, when a builder is done |
| All unit tests, and UI and e2e tests on a device | Once, in testing |
| Release build and release lint | Once, in security testing |

What you can do yourself:

- **Split big features.** A part with two or three pull requests is much faster than one with twelve.
- **Keep experiments small.** If a plan needs a long experiment, make it a part of its own.
- **Skip the review when you are in a hurry.** Say "skip the review". It took 5 to 9 minutes on the sample app, but it also found bugs that testing missed.
- **Look at your own rules.** A line like "run the full check for every pull request" in your preferences wins over these skills.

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

Two short files tell the AI how to write code when your own rules don't say it: [organizing files](../../skills/implementation/references/organizing-files.md), so that a big feature gets subfolders instead of one long list of files, and [clean code](../../skills/implementation/references/clean-code.md). `planning` already decides where each new file goes, so you can correct it before anything is built.

Your `conventions.md` always wins. If it says that packages stay flat, new code stays flat too. To change that, or to tidy up a folder that is already too full:

```text
/android-sdlc:explore From now on, features with more than about ten files get subfolders.
```

```text
/android-sdlc:flow Group the files in feature/expenses into subfolders. It must behave the same.
```

## What review looks for

Testing asks "does it do what we agreed?". Review asks "what did nobody think of?". It looks for the one fact that makes a change safe and tries to prove it. Then it goes where a search doesn't help: updates from an old version, other code that uses what you changed, names used as text, timing, unusual values and the release build.

A problem counts only when a failing test or a walk through the code proves it, so the list is short. Use it for stored data, money, sign-in, background work and shared code.

## What security testing covers

It looks for the mistakes that are common in every kind of app: secrets in the code, private data in logs, unsafe storage, open network settings, screens and files that other apps can reach, unchecked input, permissions, libraries with known problems, and a safe release build. When the feature has a login, a WebView, fingerprint unlock, encryption, sensitive screens or analytics, it checks those too.

It is not a penetration test, and it leaves out root detection, protection against tampering and certificate pinning. Those only make sense for some apps, like banking.

The groups follow [OWASP MASVS](https://mas.owasp.org/MASVS/), the common standard for mobile app security.

## When a rule isn't enough

You correct Claude, and next week it makes the same mistake again. Tell `explore`:

```text
/android-sdlc:explore I keep correcting hard-coded strings in Composables. Make it stop.
```

It looks for something that stops the mistake, in this order: code that makes it impossible, a lint rule that names the right way, a failing test, and a written rule only as the last choice.
