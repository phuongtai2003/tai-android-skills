---
name: security-testing
description: Check an Android feature or a whole app for common security and privacy mistakes, and write a report with evidence. Use after testing, before a PR or a release, or for 'is it safe?' and 'is it leaking data?'. Not for penetration tests, attacks on servers, or root and tamper protection.
argument-hint: "[model=<agent>] [feature name, and part number if it was split, or the whole app]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Security testing

Find the common mistakes that put users at risk, before someone else does.

## Objective

A report in the chat, ready for the pull request, with every problem and its proof, and the names of the checks that passed.

## Prerequisites

- **Who does it.** From `flow`, or when the developer named a model or another agent (`model=sonnet`, `model=codex`, or in words), give this to a new worker, as in [delegating.md](../flow/references/delegating.md). Otherwise, or if you are the worker, do it right here and don't ask for one.

## Step 1: Set the scope

Read the diff against the target branch file by file: code, resources, manifest, Gradle, new files, and the existing code it passes data to. If everything is merged, find its commits with `git log --stat`. Check the whole app only when asked. Ask about anything that the requirements and the plan don't mention, like a new receiver or permission.

Work out which private data the feature handles, and where it comes in, is kept and goes out.

## Step 2: Let the tools look first

Run release lint, read the merged manifest, and look up the libraries that were added or updated. See [references/commands.md](references/commands.md).

Every security warning and every open component in the manifest ends up in the report as a problem, or with the reason why it is safe. "Not part of this feature" is not a reason.

## Step 3: Go through the checks

Work through [references/checks.md](references/checks.md) and read the code behind every hit. A match in a search is a lead, not a problem.

With a device, use the feature with made-up data, then look at the log and the app's files. Ask before you use a device that you did not start yourself.

## Step 4: Report

A check passes, fails, could not run, or doesn't apply. Use [references/report-template.md](references/report-template.md), short as in [short-docs.md](../flow/references/short-docs.md). Then, if there is a plan, fill in the line under "Checks" (`- [ ] Security testing: <verdict>, <date>, <commit>`, ticked when it is Ready), with that heading if it is missing, and add a step "Fix: ..." for each problem that must be fixed. A worker leaves both to the lead. Write a report file only when the developer or the project's rules ask for one.

## Constraints

- **Who added a problem doesn't matter** for how serious it is. Call one "already there" only after `git log -- <file>` shows it.
- **No misuse, no problem.** Say who could misuse it and how.
- **Hide what you find.** Never copy a whole secret or real user data into the report. A secret that was ever committed must be replaced, because it stays in git.
- **Test only this app.** Don't attack servers or other apps.
- **Don't change the app.** The fix belongs to `implementation`.
- **This is not a penetration test.** Recommend one for payments, health data or a high risk of attack.

**Reply:** the report, with the must-fix problems first. If something must be fixed, go back to `implementation`, then run `testing` and this phase again for what changed. If the feature was split, go on to `planning` for the next part.
