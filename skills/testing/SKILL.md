---
name: testing
description: Run the unit, UI and end-to-end tests of an Android feature, record evidence (screenshots, videos, logs, test results), and report whether each acceptance criterion is met. Use after a feature is implemented, when the developer asks to test, verify, demo or prove that it works, or wants a test report or evidence for a PR.
argument-hint: "[model=<model>] [feature name, and part number if it was split]"
---

# Testing

## Purpose

Show the developer, with evidence, whether the feature does what was agreed.

## End goals

- `docs/features/<feature>/test-report.md` (or `test-report-part-<n>.md`), with a result for every acceptance criterion.
- `docs/features/<feature>/evidence/`, with the screenshots, videos and logs behind those results.

## How to do it

1. **List what to prove.** Take the criteria and the test cases from the plan, which holds the text of both. For a split feature, that is only what this part completes. An older plan has no `## Criteria` section. Then read the criteria it names in `requirements.md`, and only those.
2. **Find a device.** Run `adb devices`. If there is none, start an emulator if one exists, or ask the developer to connect a device. If there is still none, run everything that doesn't need one, check that the UI tests compile, and carry on. On a personal phone, ask before you run anything: UI tests reinstall the app and erase its data.
3. **Run the unit tests** for the modules that changed, with `--rerun` so that Gradle really runs them, and `--continue` so that one failure doesn't hide the rest. `UP-TO-DATE` or `FROM-CACHE` means that nothing ran. Save the output as evidence.
4. **Run the UI and e2e tests** on the device.
5. **Use the app like a user.** Install the debug build, walk through each criterion, and record it. Try the unhappy paths too: no network, rotation, back, app killed in the background.
6. **Look at your evidence.** Open every screenshot and check that it shows what you say it shows.
7. **Give each criterion one result** and write the report.

| Result | Meaning |
|---|---|
| PASS | It ran now, it worked, and the evidence shows it |
| FAIL | Any part of it ran and did not do what the criterion says |
| INCONCLUSIVE | It ran, but the evidence proves only part of it. Example: unit tests pass, but the criterion is about what the user sees |
| NOT RUN | Nothing that checks it could run. Say why |

## Running on another model

The developer can add `model=<name>` (`haiku`, `sonnet`, `opus` or `fable`) or say it in words. Without it, do the work here, with the model of this session.

With a model, start the agent `android-sdlc:tester` on it. (If you are that agent, skip this section.) Give it the project folder, the path of the plan and the developer's own words. Give paths instead of retelling the files. It ends with its questions when it has any. Ask them yourself, and send the answers to the same agent. If the model is not available, say so and ask. Don't quietly use another one.

When it is done, open the evidence yourself and check what the report says against it: every number, every screenshot behind a PASS, and the code behind every FAIL. Smaller models get details wrong. Don't run the tests again. Send mistakes back to the same agent, and report only what you checked.

## Recording evidence

Name each file after the criterion it proves.

```bash
E=docs/features/<feature>/evidence && mkdir -p "$E"

# Screenshot
adb exec-out screencap -p > "$E/AC-1-success.png"

# Video: start it in the background, do the flow, then copy the file
adb shell screenrecord --time-limit 60 /sdcard/AC-1.mp4
adb pull /sdcard/AC-1.mp4 "$E/"

# Errors from the app
adb logcat -d '*:E' > "$E/errors.log"
```

Use test accounts and made-up data. Evidence often ends up in a PR, so it must not show real people's details.

## Rules

- **Only report what ran in this session.** Without a device, nothing the user sees or taps can be a PASS, even when all unit tests pass.
- **Leave manual checks to the developer,** like opening a file in another program. Give them the steps. It becomes a PASS when they confirm it, and the report says that they did.
- **Run a failing test again** before you decide. If it passes the second time, report it as flaky, not as a PASS.
- **Don't change the app or the tests here.** Find the cause of a failure and report it. The fix belongs to `implementation`, and then you test again.

## Output

```
# <Feature> test report
Date, commit, device and Android version, or "no device"

## Verdict             Ready, or Not ready and why
## Criteria            table: AC | result | how it was checked | evidence (link)
## Test runs           table: command | passed | failed | not run
## Problems found      steps to reproduce, expected, actual, likely cause
## Not covered         what nobody has checked yet, and how to check it by hand
```

"Ready" means that every criterion is PASS. Anything else is "Not ready", and the developer decides whether to accept it.

## When finished

Show the developer the verdict, the criteria table and the key screenshots. If something failed, go back to `implementation`. Otherwise the next phase is `security-testing`.
