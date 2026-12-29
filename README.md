# Tai Android Skills

Eleven Claude Code skills for Android work, from the first idea to code that is tested and checked for security problems.

An AI that starts coding straight away guesses: what the feature should do, how your project is built, and whether the result works. These skills replace the guessing with small steps. Each step ends in a file or a proof that you can read, correct and approve. Your session works like a tech lead: it designs, plans and checks, and gives the building and testing to fresh workers. You stay in charge, and every session follows the same rules.

## Install

You need [Claude Code](https://code.claude.com/docs). The [Android CLI](https://developer.android.com/tools/agents/android-cli) is optional, but the skills can show you more with it, like [how a screen looks without a device](docs/guide/how-it-works.md#with-the-android-cli).

```bash
claude plugin marketplace add phuongtai2003/tai-android-skills
```

```bash
claude plugin install android-sdlc@tai-android-skills
```

The installed plugin is a copy. To get a newer version:

```bash
claude plugin marketplace update tai-android-skills
```

```bash
claude plugin update android-sdlc@tai-android-skills
```

To try the skills for one session without installing, clone this repo and start Claude Code in your Android project:

```bash
claude --plugin-dir /path/to/tai-android-skills
```

## Get started

1. Run [`/android-sdlc:explore`](skills/explore/SKILL.md) once in your project. It learns how your code is written and saves the rules.
2. Use [`/android-sdlc:flow`](skills/flow/SKILL.md) for everything else.

That's it. `flow` uses the other skills for you. Want to see it on a sample app first? [scenarios/](scenarios/README.md) has 29 small demos.

## Usage

### Just use `/android-sdlc:flow`

It reads your request, picks a playbook, and tells you which one in its first message.

```text
/android-sdlc:flow Show the total of all expenses at the top of the list.
```

```text
/android-sdlc:flow The Export button gets stuck when I close the sheet while it is exporting.
```

```text
/android-sdlc:flow Move AddExpenseViewModel from LiveData to StateFlow. It must behave the same.
```

| Playbook | For | What it won't do |
|---|---|---|
| [feature](skills/flow/playbooks/feature.md) | New or changed behavior, or a feature that is halfway | Build before you approve the plan |
| [bug fix](skills/flow/playbooks/bug-fix.md) | Something that should work and doesn't | Change code before it has seen the bug |
| [refactoring](skills/flow/playbooks/refactoring.md) | The same behavior in better code | Change code before tests hold the behavior |
| [investigation](skills/flow/playbooks/investigation.md) | A question whose answer needs proof | Change your code |

It stops when it has a question that only you can answer, when a plan needs your approval, and when a part of a split feature is ready for review.

### The phases of a feature

![The normal path of a feature is one row: Explore, Requirements, Clarification, Planning, Implementation, Testing, Security testing, Done. Design and Splitting are optional steps between Clarification and Planning, and Review is one between Implementation and Testing. Arrows under the row go back to an earlier phase.](docs/flow.svg)

- **The row** is the normal path. Run Explore once, and again when the project has changed.
- **Above the row** are the optional phases.
- **The arrows below** go back, like Testing sending a failure to Implementation.

### A lead and its workers

| | Does | Never does |
|---|---|---|
| **Lead:** your session | Requirements, design, plan, briefs, checking the results | Write app code, except a few lines that it knows already |
| **Worker:** starts fresh for each piece of work | Building, review, testing, security testing | Decide the design, approve anything, or check its own code |

There is one [worker](agents/worker.md) for every job. The skill that the lead names in the [brief](skills/flow/references/delegating.md) makes it a builder, a reviewer or a tester.

### Choose models

A strong model for the lead and a faster one for the workers is a good mix. Start Claude Code with the strong one, or switch with `/model`, and name the other:

```text
/android-sdlc:flow build=sonnet <idea>
```

More in [the guide](docs/guide/models.md).

## Skills

`flow` runs these for you. Call one directly when you want only that step:

```text
/android-sdlc:review What could my last commit break?
```

| Skill | Use it when | You get |
|---|---|---|
| **Understand** | | |
| [explore](skills/explore/SKILL.md) | You are new to a project, want its rules written down, or keep correcting the same mistake | `docs/project-overview.md`, `.claude/rules/` |
| **Decide** | | |
| [requirements](skills/requirements/SKILL.md) | You have an idea, a ticket or a spec, and want to know if it can be built | `requirements.md` |
| [clarification](skills/clarification/SKILL.md) | You want to be asked what is still missing | `requirements.md`, now `Clarified` |
| [design](skills/design/SKILL.md) (optional) | The feature has new UI, and you have Figma, screenshots or a feeling | `design.md` |
| [splitting](skills/splitting/SKILL.md) (optional) | The feature is too big for one PR | `parts.md` |
| [planning](skills/planning/SKILL.md) | You want to review how it will be built before any code | `plan.md`, for your approval |
| **Build** | | |
| [implementation](skills/implementation/SKILL.md) | The plan is approved | Code, plus unit, UI and e2e tests |
| **Prove** | | |
| [review](skills/review/SKILL.md) (optional) | You don't trust a change yet, or it touches something risky | `review.md`, and a failing test for each problem |
| [testing](skills/testing/SKILL.md) | You want proof that it does what was agreed | `test-report.md`, `evidence/` |
| [security-testing](skills/security-testing/SKILL.md) | You want to know if it is safe to ship | `security-report.md` |
| **Run it all** | | |
| [flow](skills/flow/SKILL.md) | You have a feature, a bug, a refactoring or a hard question | The steps that fit, and their proof |

### Without typing a command

Claude often does a plain request directly, without any of these skills. To change that for a project, let `explore` add one line to your preferences. It asks you about it, or say:

```text
/android-sdlc:explore From now on, use flow for every feature, bug and refactoring.
```

With that line, all 15 plain requests in [scenario 21](scenarios/21-plain-requests.md) loaded the right skill, or none when none was needed. Without it, only one of the six we tried did. A command always works.

## Guide

- [How it works](docs/guide/how-it-works.md): the lead and its workers, the files, which phases you need, where the time goes, how new code is organized, and what review and security testing look for
- [Models](docs/guide/models.md): one model for the lead, another for the workers
- [Try it on your project](docs/guide/try-it.md): a first run, step by step
- [What has been tried](docs/guide/what-has-been-tried.md): what we ran, what we found, and what nobody has run yet

## Change the skills

The skills follow the [Agent Skills](https://agentskills.io/home) format, with a short header like [pstack](https://github.com/cursor/plugins/tree/main/pstack) and steps like [android/skills](https://github.com/android/skills):

```
.claude-plugin/         plugin and marketplace info
agents/worker.md        the one agent that builds, reviews and tests, each time from a brief
docs/                   the guide and the picture above
scenarios/              demos on a sample app
skills/<name>/
├── SKILL.md            what it does, when to use it, and its steps
└── references/         templates, checklists and commands, read only when a step needs them
skills/flow/playbooks/  the steps for a feature, a bug fix, a refactoring and an investigation
skills/flow/references/ how the lead briefs and checks a worker, and the principles for both
```

- **The header** has four lines: name, description, argument hint and allowed tools. GitHub shows it as a table. Keep it that short.
- **The description** says what the skill does, "Use when" and "Not for". Claude reads it in every session to decide when to load the skill. The rest is loaded only when the skill runs.
- **`allowed-tools`** lets a skill read the files of this plugin without asking you, and gives no other permission. Claude Code may still ask in a session that you continue, and when an agent does the phase. Say yes if the file is in this plugin's folder.
- **SKILL.md** has an objective, prerequisites, numbered steps, constraints, and a **Reply** line with what to hand back.
- **A new kind of work is a new skill, not a new agent.** The worker loads the skill that its brief names. Then add a row to the table in `delegating.md`.
- **Keep it short and in plain words.** Move templates and long tables to `references/`. Leave out what Claude knows anyway and rare side cases: every extra detail is one more thing to misread. Keep the rules that ask for proof.
- **If you change a file name or a heading,** check the skills that read it.

Check the repo after a change:

```bash
claude plugin validate --strict .claude-plugin/plugin.json
```

Then raise `version` in `.claude-plugin/plugin.json`, so that installed copies can update.

## Disclaimer

AI can make mistakes. Read the plans, the code and the reports before you rely on them.

## Thanks

The text is our own and written for Android. The ideas come from:

- [pstack](https://github.com/cursor/plugins/tree/main/pstack) (MIT): one front door with playbooks, a lead that owns the design and hands the work to fresh workers, principles that both follow, a review that counts only proven problems, the one fact that makes a change safe, a map for driving the app, and turning repeated corrections into checks. pstack prefers code over plans and rarely stops to ask. We keep the plan and your approval, because that is what a team can review.
- [android/skills](https://github.com/android/skills) (Apache 2.0): the layout of the skill files. It covers single Android topics, like edge-to-edge or R8, and works well next to these skills.
- [mobile-security-skills](https://github.com/dweinstein/mobile-security-skills): the choice of security checks. It goes deeper and also covers iOS.
