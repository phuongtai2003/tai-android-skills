---
name: testing
description: Test a built Android feature, record evidence, and report whether each acceptance criterion is met. Use when a feature is built, or for 'test it', 'prove that it works', 'demo it' or a test report for a PR. Not for setting up test libraries or finding the cause of a bug.
argument-hint: "[model=<model>] [feature name, and part number if it was split]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Testing

Show the developer, with evidence, whether the feature does what was agreed.

## Objective

In `docs/features/<feature>/`: `test-report.md` (or `test-report-part-<n>.md`) with a result for every criterion, and `evidence/` with the proof.

## Prerequisites

- **A device or emulator.** Run `adb devices`. If there is none, start an emulator, ask about a remote device (`android device remote` when signed in), or ask for a device. If there is still none, run the rest, check that the UI tests compile, and render previews of the changed screens.
- **Ask before you use a device that you did not start yourself.** UI tests erase the app's data, and another session may be using it. If the developer said that there is no device, don't use one that shows up later. Use only one (`ANDROID_SERIAL`).
- **Who does it.** From `flow`, or when the developer named a model (`model=<name>`, or in words), give this to a new `android-sdlc:worker`, as in [delegating.md](../flow/references/delegating.md). Otherwise, or if you are the worker, do it right here and don't ask for a model.

## Step 1: Run the tests

Take the criteria and test cases from the plan. This is the one time that everything runs, so run each thing once and save its output as evidence:

1. The unit tests of the changed modules, with `--rerun`, because `UP-TO-DATE` and `FROM-CACHE` mean that nothing ran, and `--continue`, so that one failure doesn't hide the rest.
2. The project's other tests, without `--rerun`.
3. The UI and e2e tests, on the device.

## Step 2: Use the app like a user

Start from `docs/app-map.md` if it exists. Read [references/android-cli.md](references/android-cli.md) first: it taps by text instead of by position, falls back to annotated screenshots for WebViews or custom views, and says how to check what a tap did (`layout --flat` or `--full`). Walk through each criterion, the unhappy paths too, and record it as in [references/recording-evidence.md](references/recording-evidence.md). Without a device, do this with previews and their `--component-tree` for what they can show. Open every screenshot and check that it shows what you say. Write what you learned about using the app into the map, with [references/app-map-template.md](references/app-map-template.md).

## Step 3: Give each criterion one result

| Result | Meaning |
|---|---|
| PASS | It ran now, it worked, and the evidence shows it |
| FAIL | Any part of it ran and did not do what the criterion says |
| INCONCLUSIVE | It ran, but the evidence proves only part of it. Example: unit tests pass, but the criterion is about what the user sees |
| NOT RUN | Nothing that checks it could run. Say why |

Write the report with [references/report-template.md](references/report-template.md).

## Constraints

- **Only report what ran in this session.** Without a device, nothing the user taps, scrolls or navigates can be a PASS. How a screen looks can, with both of these: a rendered preview of the real screen that you opened, and a passing unit test that the app reaches this state. Write "seen in a preview" next to it.
- **A criterion with a failing test is never a PASS,** even when the cause sits elsewhere. It is FAIL if the user gets a wrong result, otherwise INCONCLUSIVE. Name the bug behind it.
- **Run a failing test again.** If it passes the second time, report it as flaky, not as a PASS.
- **Don't change the app or the tests.** Report the cause. The fix belongs to `implementation`.

**Reply:** the verdict, the criteria table, the key screenshots, and the steps for what only the developer can check by hand. If something failed, go back to `implementation`. Otherwise the next phase is `security-testing`.
