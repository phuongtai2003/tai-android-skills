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

## Step 1: Read

- **`requirements.md`, and `design.md` if it exists.** Settle open questions that would change the plan. For one part, read only what `parts.md` and the reports of earlier parts say about it.
- **The code you will change,** who calls it, and the closest existing feature to copy. Every file name in the plan is one you saw, or is marked as new.

## Step 2: Shape the solution

Name the data first: types that can't hold an impossible combination, and one owner for each piece of state. Then decide which layer owns what, how errors reach the user, and what survives rotation and app kill. Place the new files with [organizing-files.md](../implementation/references/organizing-files.md), because the builder uses the paths of the plan.

When something is unknown, answer it with one short experiment outside the app's code. Stop as soon as you have the answer, because planning is not building. What takes longer goes under "Risks" and becomes the first step.

## Step 3: Write the plan

Use [references/plan-template.md](references/plan-template.md).

- **Steps** are small, name their files, and leave the project building with tests passing.
- **A step's check** is the fastest command that proves it, usually the tests of one module. Don't put checks of the whole project, release builds or device tests into steps. `testing` and `security-testing` run those once, at the end.
- **Pull requests** are as few as a reviewer can still read.
- **Test cases** cover every criterion at the cheapest level that proves it: unit, UI, e2e, and manual only for what code can't check.
- **It is enough on its own.** Builder and tester read only the plan and the code, so copy the text of each criterion, and give each step its texts and limits.
- **It is short.** Every agent reads it, so stay under 30 KB. Leave out what the code shows and code beyond signatures.

## Constraints

- **Only the developer can approve.** Change the plan until they do, then set the status to `Approved`.
- **No production code** in this phase.

**Reply:** the decisions most worth checking, and the question whether the plan is approved. The next phase is `implementation`.
