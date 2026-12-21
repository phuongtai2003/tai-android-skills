---
name: splitting
description: Break a big Android feature into small parts that can each be built, reviewed and merged on their own, usually one PR per part. Use when a feature spans several screens, modules or layers, when the developer asks to split work into PRs, milestones or increments, or when a plan would be too big to review at once. Optional phase.
argument-hint: "[feature name, plus how you would like to split it]"
---

# Splitting

## Purpose

Turn one big feature into small parts, so that each one is easy to build, review and undo. This phase is optional.

## End goals

`docs/features/<feature>/parts.md`, where every part says exactly what to build, what to leave out and when it is done. A new session should be able to pick up any part by reading that file.

## How to do it

If `parts.md` already exists, update it. Leave the parts that are done as they are.

1. **Read** `requirements.md`, `design.md` if it exists, and the code the feature touches.
2. **Decide if a split is needed.** One PR is enough when a reviewer can read the whole change in one sitting, roughly 400 changed lines or fewer. In that case say so, skip the file and go to `planning`.
3. **Start from the developer's idea** if they gave one. Keep what works, say plainly what doesn't, and show your version next to theirs so they can choose.
4. **Cut the feature into parts.** A good part:
   - does one thing you can describe in a sentence
   - builds, passes its tests and leaves the app working after it is merged
   - gives something you can see or test, so prefer a thin slice through all layers over "all the data code, then all the UI"
   - hides unfinished work from users, for example behind a feature flag or by not linking the screen yet. A button that does nothing is unfinished work
5. **Put them in order.** What others depend on goes first, then what is most risky or unknown. Say which parts can be built at the same time.
6. **Check nothing is lost.** Every acceptance criterion belongs to exactly one part: the part that completes it. If only tests can show it until a later part lands, say so.
7. **Agree with the developer** on the parts and their order, then write the file.

## Output

```
# <Feature> parts

## Overview
table: part | goal | depends on | size (S, M or L) | status (To do, In progress, Done)

## Part 1: <name>
Goal:            one sentence
Build:           what is included
Leave out:       what a later part will do
Touches:         modules or areas
Completes:       AC-1, AC-4
Hidden by:       flag or other way, or "nothing to hide"
Done when:       what you can see or run
```

Repeat the last block for each part. Aim for two to six parts. If you need more, the feature is probably several features.

## When finished

Show the overview table. The next phase is `planning`, one part at a time. Plan each part just before building it, because earlier parts change the code that later parts build on.
