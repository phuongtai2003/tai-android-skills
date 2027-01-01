---
name: implementation
description: Build an Android feature from its approved plan, step by step, with tests. Use when a plan is approved and the developer says to start, continue or resume, or wants the problems from a review, test or security report fixed. Not for a feature without a plan, or a bug whose cause nobody knows.
argument-hint: "[model=<agent>] [feature name, and part number if it was split]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Implementation

Turn the approved plan into working code that looks like the rest of the project.

## Objective

Every step of the plan is done and ticked, its tests are written, and build, unit tests and lint pass for the modules you touched.

## Prerequisites

- **An approved plan:** `docs/features/<feature>/plan.md` (or `plan-part-<n>.md`). If it is not `Approved`, ask for that first. For a bug fix or refactoring from `flow`, the brief takes its place.
- **Who does it.** From `flow`, or when the developer named a model or another agent (`model=sonnet`, `model=codex`, or in words), give this to a new worker, as in [delegating.md](../flow/references/delegating.md). Otherwise, or if you are the worker, do it right here and don't ask for one.

## Step 1: Find where to start

Problems that a review, a test or a security test found come first. They are steps in the plan that start with "Fix", or in the message or a report. Otherwise start at the first step without a tick. Read `requirements.md`, the plan and the feature it says to copy, and other documents only when the plan points to them. Run the build and the unit tests of the modules you will change once, so that you know what was already broken.

## Step 2: Do one step at a time

1. **Write the test and see it fail** for the right reason. Take the expected value from the criterion, not from the code.
2. **Write the smallest code that makes it pass,** clean and in the right place: follow [references/clean-code.md](references/clean-code.md) and [references/organizing-files.md](references/organizing-files.md). If Android Studio is open (`android studio check`), `android studio analyze-file` checks compiler errors and lint on a touched file in seconds.
3. **Run the step's check, then tick the step.** Check only the module you changed, not the whole project. If the check could not run, leave it unticked and write down why.

## Step 3: Look at the UI, then write its tests

If the project can render previews, write one for each new or changed state of a screen, render it with `--component-tree` and `--daemon` as in [android-cli.md](../testing/references/android-cli.md), open the image, and check the component tree for spacing, states and accessibility. Fix what looks wrong. Then write the UI and e2e tests that the plan names. Make sure they compile, or that their syntax is right, and list them as "not run". `testing` runs them once, for the whole feature. If a step can't be built without a device, use only one that you started yourself or that the developer named.

## Step 4: Check once at the end

After your last step, format the code the way the project does, build the app, run unit tests and lint of the modules you touched, and read your own diff against `clean-code.md`. Remove leftovers. Leave the release build and the rest of the project to the later phases, and never use `--rerun-tasks`, because it builds everything again.

## Constraints

- **Follow the project:** `preferences.md`, then `conventions.md`, then the closest code, then your own taste.
- **When the plan is wrong:** for a small difference, correct the plan where it is wrong and name the difference in your reply. For a big one, like a new library or a criterion that can't be met, stop and agree on a new plan.
- **Fix causes, not symptoms.** After two failed fixes, test what both took for granted before you try a third.
- **Keep tests honest.** Never delete, skip or weaken one to get it green.
- **Stay in scope.** Mention other problems instead of fixing them.
- **Protect user data.** None in logs, analytics or test files.
- **Leave git to the developer.**

**Reply:** what was built, what differs from the plan, and which checks passed, failed or did not run. If the feature was split and has no tickets, update the part in `parts.md`. The next phase is `review` if the change is risky (stored data, money, sign-in, background work, shared code), otherwise `testing`.
