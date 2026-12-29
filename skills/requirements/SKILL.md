---
name: requirements
description: Turn a feature idea, ticket or spec for an Android app into clear requirements with acceptance criteria and a feasibility check. Use when the developer describes a new feature, changes what a feature should do, or asks whether something can be built and with which technology. Not for bugs or refactoring.
argument-hint: "[feature description, ticket or file]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Requirements

Work out what a feature does, whether this project can have it, and with which technology.

## Objective

`docs/features/<feature>/requirements.md`, readable in a few minutes, without code.

If the file already exists, edit only what the change touches, and correct old decisions that it overrules. Keep the status `Clarified` unless a new question opens, and name the files and code that no longer match.

## Step 1: Collect

Read what the developer gives, the project rules, and the code this feature touches. Ask only if you can't tell what the feature is. Other gaps go to "Open questions".

## Step 2: Write the flow and the criteria

The flow is what the user does: the main path, then errors, empty and cancelled. Number the criteria `AC-1`, `AC-2` and so on, and never reuse a number. Each one can be answered with yes or no:

- Good: "**AC-2** Without internet, Export shows an offline message with Retry and creates no file."
- Bad: "Export should handle errors well."

## Step 3: Check feasibility

Does the data exist? Do Android and Google Play allow it? Does it break stored data or other screens? Must something else exist first?

Take proof from the code, the official Android docs (`android docs search` and `android docs fetch`, see [android-cli.md](../testing/references/android-cli.md)), or the official page itself, not from memory. Mark the rest "not checked". The verdict is **feasible**, **feasible if** (what must happen first), or **not feasible** (why, and the closest thing that is).

## Step 4: Choose the tech

Prefer what the project uses. When there is a real choice, recommend one. When Android Studio is open, check current versions with `android studio version-lookup` instead of guessing. When the feature relies on a specialized Android API or domain (for example on-device AI, ML Kit, CameraX, or Wear), check `android skills find <keyword>` and note any matching official skills to suggest—don't install them without approval. Mark every new library, because the developer must approve it.

## Step 5: Write the file

Use [references/requirements-template.md](references/requirements-template.md), and keep it short as in [short-docs.md](../flow/references/short-docs.md). What nobody said and the code doesn't show goes under "Assumptions".

**Reply:** answers to the developer's own questions first, then the verdict, the biggest risk and the top open questions. The next phase is `clarification`. If the change is small and the developer says it is clear, set the status to `Clarified` and go to `planning`.
