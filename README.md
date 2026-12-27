# Tai Android Skills

Nine Claude Code skills that cover the whole life of an Android feature, from the first idea to code that is tested and checked for security problems, and one more that runs them for you in one go.

**Why this repo exists.** An AI that starts coding straight away guesses: what the feature should do, how your project is built, and whether the result works. These skills replace the guessing with small steps. Each step ends in a file that you can read, correct and approve, and the next step starts from that file. You stay in charge, and every session follows the same rules.

## The flow

![The normal path is one row: Explore, Requirements, Clarification, Planning, Implementation, Testing, Security testing, Done. Design and Splitting are optional steps between Clarification and Planning. Arrows under the row go back to an earlier phase.](docs/flow.svg)

- **The row** is the normal path. You don't need Explore for every feature: run it once, and again when the project has changed.
- **Above the row** are the optional phases. Skip **Design** when there is no new UI, and **Splitting** when the feature fits in one PR.
- **The arrows below** go back. A phase can repeat itself, like Clarification asking another round, or return to an earlier one, like Testing sending a failure to Implementation.

## The skills

| # | Skill | Purpose | You give | You get |
|---|---|---|---|---|
| 1 | [explore](skills/explore/SKILL.md) | Learn the project and write down its rules | The project, your preferences | `docs/project-overview.md`, `.claude/rules/` |
| 2 | [requirements](skills/requirements/SKILL.md) | Work out what the feature does and if it can be built | An idea, ticket or spec | `requirements.md` |
| 3 | [clarification](skills/clarification/SKILL.md) | Find the holes and close them with you | Answers to short rounds of questions | `requirements.md`, now `Clarified` |
| 4 | [design](skills/design/SKILL.md) (optional) | Agree on how it looks, feels and moves | Figma link, screenshots or a description | `design.md` |
| 5 | [splitting](skills/splitting/SKILL.md) (optional) | Cut a big feature into parts, one PR each | Your idea of the parts, if you have one | `parts.md` |
| 6 | [planning](skills/planning/SKILL.md) | Decide how to build and test it | A review and your approval | `plan.md` |
| 7 | [implementation](skills/implementation/SKILL.md) | Build it, following the plan and the project rules | An approved plan | Code, plus unit, UI and e2e tests |
| 8 | [testing](skills/testing/SKILL.md) | Prove that it does what was agreed | A device or emulator | `test-report.md`, `evidence/` |
| 9 | [security-testing](skills/security-testing/SKILL.md) | Find the common mistakes that put users at risk | A device or emulator, if you have one | `security-report.md` |

And one that runs the others:

| Skill | Purpose | You give | You get |
|---|---|---|---|
| [flow](skills/flow/SKILL.md) | Run 2 to 9 in one go, stopping only for your answers and your approval | An idea, and a model for planning and for building if you like | Everything above |

Every skill file has the same shape: a description, the purpose, the end goals, how to do it, and what comes next.

### What ties the phases together

- **Acceptance criteria.** `requirements` numbers them `AC-1`, `AC-2` and so on. The plan, the tests and the test report all use the same numbers, so you can follow one criterion from idea to evidence.
- **Files, not chat history.** You can close the session after any phase and continue tomorrow, or let a teammate continue.
- **Two gates that only you can open.** Requirements become `Clarified` with your answers, and a plan becomes `Approved` when you say so.

### Files the skills create in your Android project

```
your-android-project/
├── .claude/rules/
│   ├── conventions.md        how this project writes code
│   └── preferences.md        what you want; wins over conventions
└── docs/
    ├── project-overview.md   for newcomers
    └── features/<feature>/
        ├── requirements.md
        ├── design.md         optional
        ├── parts.md          optional
        ├── plan.md           or plan-part-1.md, plan-part-2.md, ...
        ├── test-report.md    or test-report-part-1.md, ...
        ├── security-report.md  or security-report-part-1.md, ...
        └── evidence/         screenshots, videos, logs
```

## Install

You need [Claude Code](https://code.claude.com/docs).

**Try it without installing.** Open your Android project and load the skills for one session:

```bash
claude --plugin-dir /path/to/tai-android-skills
```

**Install it for all your projects.** Run these two commands once:

```bash
claude plugin marketplace add /path/to/tai-android-skills
```

```bash
claude plugin install android-sdlc@tai-android-skills
```

The installed plugin is a copy. After the skills change, update it:

```bash
claude plugin update android-sdlc@tai-android-skills
```

When this repo is on GitHub, teammates can use `<owner>/tai-android-skills` in place of the path.

## How to use it

Call a skill by name:

```
/android-sdlc:requirements Let users export one month of expenses as a CSV file
```

Or just say what you want. Claude picks the skill that fits:

| Say something like | Skill |
|---|---|
| "I'm new here. How is this project built? Write down the rules." | explore |
| "From now on, always use Turbine for flow tests." | explore (adds one preference) |
| "Users want to export expenses to CSV. Can we do that?" | requirements |
| "What are we missing in the export requirements?" | clarification |
| "The export screen should feel calm and a bit premium." | design |
| "The budgets feature is huge. How do I cut it into PRs?" | splitting |
| "Write up how we'd build it, so I can review before any code." | planning |
| "The plan is approved, start building." | implementation |
| "Prove that it works. I need evidence for the PR." | testing |
| "Is this safe to ship? Does it leak anything?" | security-testing |

### All phases in one go

`flow` runs requirements to security testing by itself. It stops when it has questions, when the plan needs your approval, and when a part of a split feature is ready for review.

```text
/android-sdlc:flow Show the total of all expenses at the top of the list.
```

If a feature is halfway, give its name and `flow` continues from the first phase that isn't finished.

### Choosing a model

A strong model for thinking and a faster one for building is a good mix. Leave a model out, and that phase uses the model of your session.

| Command | What it does |
|---|---|
| `/android-sdlc:flow plan=opus build=sonnet <idea>` | `plan` runs requirements to planning, `build` runs implementation, testing and security testing |
| `/android-sdlc:flow plan=fable build=opus test=sonnet <idea>` | The same, with a model of its own for testing |
| `/android-sdlc:implementation model=sonnet <feature>` | Builds with Sonnet |
| `/android-sdlc:testing model=haiku <feature>` | Tests with Haiku |
| `/android-sdlc:security-testing model=opus <feature>` | Looks for security problems with Opus |

You can use `haiku`, `sonnet`, `opus` and `fable`, or say it in words. The chosen model works in a subagent. It can't talk to you directly, so your session passes on its questions and checks its work. For building, testing and security testing there is an agent in [agents/](agents) with only the tools it needs.

Your own session mostly passes work on and checks it, so it doesn't need the strongest model. Its model is the one you pay for the longest.

Be careful with a small model for testing. When we tried Haiku, its first test report had four mistakes. The session found them and had them corrected.

### What security testing covers

It looks for the mistakes that are common in every kind of app: secrets in the code, private data in logs, unsafe storage, open network settings, screens and files that other apps can reach, unchecked input, permissions, libraries with known problems, and a safe release build. When the feature has a login, a WebView, fingerprint unlock, encryption, sensitive screens or analytics, it checks those too.

It is not a penetration test, and it leaves out root detection, protection against tampering and certificate pinning. Those only make sense for some apps, like banking.

The groups follow [OWASP MASVS](https://mas.owasp.org/MASVS/), the common standard for mobile app security. The selection was inspired by [mobile-security-skills](https://github.com/dweinstein/mobile-security-skills), which goes deeper, also covers iOS, and is a good next stop for apps with a high risk.

### You don't always need every phase

| Size of the work | Phases |
|---|---|
| Small change, no new UI | requirements, planning, implementation, testing, and security testing if it touches data, network or other apps |
| Normal feature | requirements, clarification, design, planning, implementation, testing, security testing |
| Big feature | all of them, then planning to security testing again for each part |
| Typo or one-line fix | none, just ask for it |

## Demo scenarios

Want to see the skills first, or show them to someone? [scenarios/](scenarios/README.md) has 24 small demos on a sample app: what to say, what to answer, and what you should see. One command prepares each of them, and you can run them in any order:

```bash
scenarios/setup.sh 19
```

Number 19 takes a small change through the phases one by one in a few minutes. Number 22 does the same with a single command.

## Trial run

Then try the skills on a small feature in a project you know, so that you can judge the results.

1. **Make a branch**, so everything is easy to throw away:
   ```bash
   git switch -c try-android-sdlc
   ```
2. **Start Claude Code** with the skills loaded:
   ```bash
   claude --plugin-dir /path/to/tai-android-skills
   ```
3. **Teach it the project:** `/android-sdlc:explore`. Read `.claude/rules/conventions.md` and correct what is wrong. Everything later depends on this file.
4. **Describe a small feature:** `/android-sdlc:requirements <your idea>`
5. **Answer its questions:** `/android-sdlc:clarification`
6. **Ask for a plan:** `/android-sdlc:planning`. Read it, ask for changes, then say "approved".
7. **Build it:** `/android-sdlc:implementation`
8. **Connect a device or start an emulator, then test it:** `/android-sdlc:testing`. Open `test-report.md` and look at the evidence.
9. **Check that it is safe:** `/android-sdlc:security-testing`. Open `security-report.md` and read the problems first.

Start a new session between phases if you want to check that the files alone carry enough information. They should.

**What to look for:** Do the rules match how your team really works? Were the questions worth asking? Could a teammate review the plan? Does the evidence convince you?

## What has been tried so far

All ten skills were run on the sample app in `scenarios/`, by agents that followed the skill files. They covered a CSV export feature from idea to test report, a small change, a changed requirement, a bug that testing had to find, and a small feature taken through `flow` with Opus planning and Sonnet building. Security testing ran on two copies of the export feature. It found all three problems that we had planted in one, and reported none in the other. After the fixes, a second check came back clean.

Not tried yet: designing from a Figma file, recording evidence on a real device or emulator, and whether a plain request loads the right skill in a live session. Since security testing was added, `flow` has only been run from a feature that was already built, not from an idea. From version 0.5.0, only the `tester` agent has been run on a feature: on Sonnet it found the bug of scenario 14, and the session checked its report without running the tests again. The `builder` and `security-tester` agents, `test=` and the shorter plans have not been tried on a feature yet.

## Changing the skills

```
.claude-plugin/     plugin and marketplace info
skills/<name>/      one folder per skill, with one SKILL.md in it
agents/             the agents that build and test on another model
scenarios/          demos on a sample app
docs/flow.svg       the picture at the top, plain text that you can edit
```

- The text between the `---` lines at the top is what Claude reads to decide when to use a skill. The rest is loaded only when the skill runs.
- Keep each skill short and in plain words. Explain why a step matters instead of adding more rules.
- If you change a file name or a heading in one skill, check the skills that read it.

Check the repo after a change:

```bash
claude plugin validate --strict .claude-plugin/plugin.json
```

If you installed the plugin, raise `version` in `.claude-plugin/plugin.json`, then update it:

```bash
claude plugin update android-sdlc@tai-android-skills
```
