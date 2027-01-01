---
name: planning
description: Write an implementation and test plan for an Android feature, for the developer to review before any code. Use when requirements are clear, or for 'how would you build this?', a technical design or a test plan. Not for bug fixes or changes to one or two files.
argument-hint: "[feature name, and part number if it was split]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Planning

Decide how the feature will be built and tested, and let the developer review it while changes are cheap.

## Objective

`docs/features/<feature>/plan.md`, approved by the developer. For a split feature, one per part: `plan-part-1.md` and so on.

If the plan already exists, keep the ticks, add steps for what changed, and set the status back to `Waiting for review`.

If you are a worker, the lead shows the plan to the developer. Leave the status at `Waiting for review`, and put your open questions into your report.

## Step 1: Read

- **`requirements.md`, and `design.md` if it exists.** Settle open questions that would change the plan. For one part, read only what `parts.md` and the plans of earlier parts say about it.
- **The code you will change,** who calls it, and the closest existing feature to copy. Every file name in the plan is one you saw, or is marked as new.

## Step 2: Shape the solution

Name the data first: types that can't hold an impossible combination, and one owner for each piece of state. Then decide which layer owns what, how errors reach the user, and what survives rotation and app kill, with [android-practices.md](../flow/references/android-practices.md) where the project has no rule. Place the new files with [organizing-files.md](../implementation/references/organizing-files.md), because the builder uses the paths of the plan.

**Compare two shapes.** Sketch a second one that really differs, for example in who owns the state or where the work happens, and write how a caller would use each. Take the one where callers need to know less, and say in the plan why the other lost. A small change that copies an existing pattern needs only one.

**Settle the contract first** when the app needs something from a server that doesn't exist yet. Write `contract.md` next to the plan: endpoints, fields with their types, errors, and one example each. The app is then built against a fake that follows it.

When you are not sure about an Android API or library version, look it up with `android docs search "<words>"`, `android docs fetch <kb:// address>`, or `android studio version-lookup` (see [android-cli.md](../testing/references/android-cli.md)), or on developer.android.com. When the feature relies on a specialized Android API or domain (such as on-device AI, ML Kit, CameraX, or Wear), also check `android skills find <keyword>` for an official topic skill. When something else is unknown, answer it with one short experiment outside the app's code. Stop as soon as you have the answer, because planning is not building. What takes longer goes under "Risks" and becomes the first step.

## Step 3: Write the plan

Use [references/plan-template.md](references/plan-template.md), and keep it short as in [short-docs.md](../flow/references/short-docs.md).

- **Steps** are small, name their files, and leave the project building with tests passing.
- **A step's check** is the fastest command that proves it, usually the tests of one module. Don't put checks of the whole project, release builds or device tests into steps. `testing` and `security-testing` run those once, at the end.
- **Pull requests** are as few as a reviewer can still read.
- **Work packages** say who may change which files, so that a worker can be briefed from the plan. Only a plan with several pull requests or codebases needs them. Two packages never change the same file at the same time.
- **Test cases** cover every criterion once, at the cheapest level that proves it, out of those that the project uses: unit, preview or screenshot, UI, e2e, and manual only for what code can't check. An e2e test is only for a journey that nothing cheaper proves. If the project has no tool for one, plan a check by hand, or put the tool under "Needs approval". A preview proves how a state looks, without a device, but only together with a unit test that the app gets into that state. If the project can't render one yet, put `ui-tooling` under "Needs approval". If a matching official Android skill exists and is not installed yet, put it under "Needs approval" too so the builder can use it once approved.
- **Short plans still prove everything.** Go through each criterion word by word. If it says that something changes, loads or fails, a test case shows exactly that. Never leave a part out because the code is simple or already there.
- **It is enough without this chat.** The workers who build and test read only `requirements.md`, the plan and the code. Give each step what they can't find there, like its texts and limits.

## Constraints

- **Only the developer can approve,** and only after they could read the plan. The one exception is `plans=safe` in `orchestrator`. Change it until they do, then set the status to `Approved`.
- **No production code** in this phase.

**Reply:** the decisions most worth checking, and the question whether the plan is approved. The next phase is `implementation`.
