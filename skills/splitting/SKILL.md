---
name: splitting
description: Break a big Android feature into small parts that can each be built, reviewed and merged on their own. Use when a feature spans several screens, modules or layers, or for 'split this into PRs'. Not for cutting finished code into commits.
argument-hint: "[feature name, plus how you would like to split it]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Splitting

Turn one big feature into small parts that are easy to build, review and undo. Optional.

## Objective

`docs/features/<feature>/parts.md`, clear enough that a new session can pick up any part.

## Step 1: Decide if a split is needed

Read `requirements.md`, `design.md` if it exists, and the code. If a reviewer can read the whole change in one sitting (about 400 changed lines), say so, skip the file and go to `planning`.

## Step 2: Cut it into two to six parts

Start from the developer's idea if they have one. A good part:

- does one thing you can say in a sentence
- leaves the app building, tested and working after the merge
- is a thin slice through all layers that you can see or test
- hides unfinished work from users, for example behind a feature flag

First come the parts that others depend on, then the most risky ones. Every criterion belongs to exactly one part: the one that completes it.

## Step 3: Agree, then write the file

Settle the parts and their order with the developer, then use [references/parts-template.md](references/parts-template.md), short as in [short-docs.md](../flow/references/short-docs.md).

**Reply:** the overview table. For a ticket for each part, use `orchestrator`. The next phase is `planning`, one part at a time and just before building it, because earlier parts change the code.
