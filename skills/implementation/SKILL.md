---
name: implementation
description: Build an Android feature from its approved plan, step by step, following the project's conventions and writing unit, UI and end-to-end tests along the way. Use when a plan.md is approved and the developer says to start, continue or resume building, asks to implement a specific part of a planned feature, or wants the problems from a test report or security report fixed.
argument-hint: "[model=<model>] [feature name, and part number if it was split]"
---

# Implementation

## Purpose

Turn the approved plan into working code that looks like the rest of the project.

## End goals

- Every step in the plan is done and ticked.
- Unit, UI and e2e tests from the plan are written.
- The project builds, and unit tests, lint and `spotlessCheck` (if the project has it) pass for the modules you touched.

## How to do it

1. **Check the plan.** Open `docs/features/<feature>/plan.md` (or `plan-part-<n>.md`). If it is not `Approved`, ask the developer to approve it first. If some steps are already ticked, continue from the first one that isn't. If the test report has failures or the security report has must-fix problems, fix those first.
2. **Load the context, and no more than that.** The plan holds the criteria and the facts that its steps need, so start there. If the plan has pull requests and you build one of them, read the sections above `## Steps` and your own pull request. Open `requirements.md` and `design.md` only for something the plan leaves out or points to: find the heading with `grep -n '^#'` and read that section. An older plan has no `## Criteria` section. Then take the criteria it names from `requirements.md`. Last, read the existing feature the plan says to copy.
3. **Check the starting point.** Look at `git status` and run the build and unit tests once, so you know what was already broken before you started. Leave unrelated changes alone.
4. **Do one step at a time.**
   1. Write the test for the behavior, run it and see it fail for the right reason. For new code, add an empty version first, so that the test fails on the result and not on compiling. A test that you never saw fail may be testing nothing.
   2. Write the smallest code that makes it pass.
   3. Run the step's check.
   4. Tick the step in the plan. If a check could not run, leave the step unticked and write down why.
5. **Build the UI from `design.md`.** Use the named theme tokens, components and texts. Cover every state it lists, not only the happy path.
6. **Write the UI and e2e tests.** If no device is connected, at least make sure they compile, and list everything that needs a device as "not run".
7. **Format, then check everything at the end.** If the project uses Spotless, run `./gradlew spotlessApply` when the feature is complete and read what it changed. If it changed files outside the feature, tell the developer. Then build the app, run unit tests and lint, and read your own diff, new files included. Remove leftovers: debug logs, unused code, TODOs, comments that repeat the code.

## Running on another model

The developer can add `model=<name>` (`haiku`, `sonnet`, `opus` or `fable`) or say it in words. Without it, do the work here, with the model of this session.

With a model, start the agent `android-sdlc:builder` on it. (If you are that agent, skip this section.) Give it the project folder, the path of the plan, which pull request or steps are its own, and the developer's own words. Give paths instead of retelling the files. It ends with its questions when it has any. Ask them yourself, and send the answers to the same agent. If the model is not available, say so and ask. Don't quietly use another one.

When it is done, check its work without doing it again:

- Compare `git diff --stat` with the files the plan names.
- Read the test results Gradle wrote (`build/test-results/`) and compare their numbers with its report.
- Read the parts of the diff where a mistake costs the most: stored data, security, money, deletes, and everything that differs from the plan.
- Run the unit tests yourself only when `testing` does not come next, with `--rerun` right after the test task so that Gradle really runs them. `testing` runs them again anyway.

Send mistakes back to the same agent, and report only what you checked.

## When the plan is wrong

Plans meet reality, so this will happen.

- **Small difference** (another file, a better name, a small gap, a project rule that can't work here): do the sensible thing and note it under "Changes to the plan" in the plan file.
- **Big difference** (a new library, another architecture, a criterion that can't be met): stop, explain what you found, and agree on a new plan before going on.

## Rules

- **Follow the project first.** `preferences.md`, then `conventions.md`, then the closest existing code, then your own taste.
- **Fix causes, not symptoms.** No `!!` to silence a crash, no empty `catch`, no `delay()` to hide a race.
- **Keep tests honest.** Don't delete, skip or weaken a test to get it green. If a test is wrong, fix it and say why.
- **Keep the rules true.** If something in `conventions.md` turns out to be wrong or outdated, like a command marked "not verified" that works, correct it. Every later session trusts that file.
- **Stay in scope.** Mention other problems you notice instead of fixing them here.
- **Protect user data.** No personal data, tokens or money details in logs, analytics or test files.
- **Leave git to the developer.** Commit, push or open a PR only when asked.

## When finished

Report what was built, what differs from the plan, and which checks passed, failed or did not run. If the feature was split, update the part's status in `parts.md`. The next phase is `testing`.
