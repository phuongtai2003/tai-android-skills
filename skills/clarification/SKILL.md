---
name: clarification
description: Find the holes in an Android feature's requirements and close them with the developer, a few questions at a time. Use when requirements are drafted, or for 'what are we missing?', 'what is unclear?' or 'ask me questions about it'. Not for problems in code that is already written.
argument-hint: "[feature name]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Clarification

Find what is missing, unclear or contradictory in a feature, and settle it with the developer.

## Objective

`docs/features/<feature>/requirements.md` with no open question that would change what we build, every answer under "Decisions", and the status `Clarified`. If there is no such file, run `requirements` first.

## Step 1: Look for holes

Read the file and the code it touches. Start with "Open questions", then use [references/checklist.md](references/checklist.md). If the code or the docs have the answer, use it and say so. A choice is always the developer's.

## Step 2: Ask a short round

Up to four numbered questions, the ones that change the most first. Then wait. Say why each one matters, and recommend an option:

> **What happens to a half-finished export when the app is killed?**
> It decides whether we need background work.
> 1. Start over next time (recommended: exports take under five seconds)
> 2. Continue in the background and notify the user

Suggest improvements separately. Add one only after a yes. Rejected ones go to "Out of scope".

## Step 3: Update the file straight away

Change the flow and the criteria, keep the AC numbers, and turn the question into one line under "Decisions". The file must never say two things, and it stays short as in [short-docs.md](../flow/references/short-docs.md).

## Step 4: Repeat, then stop

Stop when the questions left would not change what gets built, or when the developer says it is enough. Move the rest to "Assumptions" and set the status to `Clarified`.

**Reply:** what changed, and the decisions. The next phase is `design` if the feature has new UI, `splitting` if it is big, otherwise `planning`.
