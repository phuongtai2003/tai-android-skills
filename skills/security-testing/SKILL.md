---
name: security-testing
description: Check an Android feature or a whole app for common security and privacy mistakes, and write a report with evidence. Use after testing, before a PR or a release, or for 'is it safe?' and 'is it leaking data?'. Not for penetration tests, attacks on servers, or root and tamper protection.
argument-hint: "[model=<model>] [feature name, and part number if it was split, or the whole app]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Security testing

Find the common mistakes that put users at risk, before someone else does.

## Objective

`docs/features/<feature>/security-report.md` (or `security-report-part-<n>.md`, or `docs/security-report.md` for the whole app), with a result for every check that applies, and the proof in `evidence/security/` next to it.

## Prerequisites

- **Only if the developer named a model** (`model=<name>`, or in words), run this in the agent `android-sdlc:security-tester`, as in [running-a-phase-in-an-agent.md](../flow/references/running-a-phase-in-an-agent.md). Otherwise, or if you are that agent, do the work right here and don't ask for a model.

## Step 1: Set the scope

Read the diff against the target branch file by file: code, resources, manifest, Gradle, new files, and the existing code it passes data to. If everything is merged, find its commits with `git log --stat`. Check the whole app only when asked. Ask about anything that the requirements and the plan don't mention, like a new receiver or permission.

Write down which private data the feature handles, and where it comes in, is kept and goes out.

## Step 2: Let the tools look first

Run release lint, read the merged manifest, and look up the libraries that were added or updated. See [references/commands.md](references/commands.md).

Every security warning and every open component in the manifest ends up in the report as a problem, or with the reason why it is safe. "Not part of this feature" is not a reason.

## Step 3: Go through the checks

Work through [references/checks.md](references/checks.md) and read the code behind every hit. A match in a search is a lead, not a problem.

With a device, use the feature with made-up data, then look at the log and the app's files. Ask before you use a device that you did not start yourself.

## Step 4: Write the report

Give each check PASS, FAIL, INCONCLUSIVE, NOT RUN, or "doesn't apply" with the reason. Use [references/report-template.md](references/report-template.md).

## Constraints

- **Who added a problem doesn't matter** for how serious it is. Call one "already there" only after `git log -- <file>` shows it.
- **No misuse, no problem.** Say who could misuse it and how.
- **Hide what you find.** Never copy a whole secret or real user data into the report. A secret that was ever committed must be replaced, because it stays in git.
- **Test only this app.** Don't attack servers or other apps.
- **Don't change the app.** The fix belongs to `implementation`.
- **This is not a penetration test.** Recommend one for payments, health data or a high risk of attack.

**Reply:** the verdict and the must-fix problems first, in one or two plain sentences each. If something must be fixed, go back to `implementation`, then run `testing` and this phase again for what changed. If the feature was split, go on to `planning` for the next part.
