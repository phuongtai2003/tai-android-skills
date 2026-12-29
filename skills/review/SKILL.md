---
name: review
description: Try to break an Android change before it ships, and prove every problem with a run. Use for 'what could this break?', a diff the developer doesn't trust yet, or risky code such as stored data, money, sign-in or background work. Not for style feedback, or for checking that a feature meets its requirements.
argument-hint: "[model=<model>] [feature name and part number, a branch, or files]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Review

Find the damage that the requirements, the plan and the tests left out. Listing the callers is not the job, because a search does that.

## Objective

A report in the chat, ready for the pull request. Every problem in it has a proof that the developer can run again.

## Prerequisites

- **Fresh eyes.** From `flow`, when this code was written in this session, or when the developer named a model, give this to a new `android-sdlc:worker`, as in [delegating.md](../flow/references/delegating.md). Otherwise, or if you are the worker, do it right here and don't ask for a model.

## Step 1: Get the change

Read the diff against the target branch file by file, with uncommitted and new files. If everything is merged, find its commits with `git log --stat`. Say in two lines what the change is meant to do. Read the changed tests too, because one of them may have caught the problem before.

## Step 2: Find the one fact that makes it safe

Most risky changes are safe because of one fact, like "nothing else reads this saved key". Check it first. If it doesn't hold, you have your first problem.

## Step 3: Look where a search stops

| Area | What breaks |
|---|---|
| **Updates from an old version** | Tables without a migration, renamed saved keys or stored enum names |
| **Others who use the code** | A new default, order or format, a value that can now be null or empty. If the project is open and synced in Android Studio, use `android studio find-usages` (see [android-cli.md](../testing/references/android-cli.md), passing `--project=<name>` if several are open) alongside grep to catch overloads, extensions and XML references |
| **Names used as text** | JSON fields, routes, deep links, analytics events |
| **Timing** | Double tap, rotation, cancel, two writes at once, app killed |
| **Unusual values** | Zero, negative, empty, very many, another language or time zone |
| **The release build** | R8 removes or renames something. Check the release `.apk` or `.aab` with `android analyze --analysis=optimization` |

## Step 4: Prove it

For each suspicion, write the smallest test that calls the real code and fails if you are right. Take the expected value from the requirement.

- **It fails:** a problem. Leave the test there for the fix.
- **It passes:** you were wrong. Delete the test and note it under "Checked and fine".
- **No test can show it:** walk through the bad case line by line. If you can't, it is not a problem.

## Step 5: Report

Use [references/report-template.md](references/report-template.md), short as in [short-docs.md](../flow/references/short-docs.md). Then, if there is a plan, fill in the line under "Checks" (`- [ ] Review: <verdict>, <date>, <commit>`, ticked when it is Ready), with that heading if it is missing, and add a step "Fix: ..." for each problem. A worker leaves both to the lead. Write a report file only when the developer or the project's rules ask for one.

## Constraints

- **No problems is a good result.** Leave out style, naming, risks that need a future change, and values that no user, server or old version would produce.
- **Only add tests.** The fix belongs to `implementation`.
- **Keep old problems apart,** with one line each at the end.
- **Ask before you use a device that you did not start yourself.**

**Reply:** the report. If there are problems, go back to `implementation`. If the developer decides not to fix one, remove its test and its step, and write one line under "Decisions" in the plan. Otherwise the next phase is `testing`.
