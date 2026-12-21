---
name: requirements
description: Turn a feature idea, ticket or spec for an Android app into a clear requirements.md with the user flow, acceptance criteria, constraints, feasibility and tech choices. Use when the developer describes a new feature, shares a ticket or PRD, asks whether something is feasible, or asks which technology fits a feature, before any design or code.
argument-hint: "[feature description, ticket or file]"
---

# Requirements

## Purpose

Take what the developer knows about a new feature and work out what it does, whether it can be built in this project, and with which technology.

## End goals

`docs/features/<feature>/requirements.md`, where `<feature>` is a short name like `transaction-export`. After reading it, anyone can say what the feature does and how we will know that it works.

This is the high-level view, short enough to read in five minutes. Leave out code. Name classes only in "Feasibility", as proof of what you found.

## How to do it

If the feature already has a `requirements.md`, this is a change. Edit only what the change touches, give new criteria new numbers, and correct any old decision it overrules. Keep the status `Clarified` unless the change opens a new question. At the end, tell the developer which other files and code no longer match: design, parts, plan, test report.

1. **Collect the input.** The feature, who it is for and why, business rules, technical limits, the flow, how errors are handled. Read any ticket, document or link the developer gives. Ask only if you can't tell what the feature is. Other gaps go to "Open questions", and the `clarification` phase deals with them.
2. **Read the project.** Follow the rules in `.claude/rules/`. If there are none, tell the developer that `explore` can create them, and carry on. Find the code this feature touches and anything similar that already exists.
3. **Write the flow** as steps the user takes. Main path first, then the other paths: errors, empty, cancelled.
4. **Write acceptance criteria.** Number them `AC-1`, `AC-2` and so on. Later phases use these numbers to plan, build and test, so each one must be something a person can check and answer yes or no.
5. **Check feasibility.** For each thing the feature needs, look for proof in the code or on the official page itself. A search summary or your memory is not proof. If you could not check something, mark it "not checked":
   - Does the API or backend give us this data?
   - Does Android allow it on our min and target SDK (permissions, background limits, storage)? Does Google Play allow it?
   - Does it break anything we already have (stored data, old app versions, other screens)?
   - Is something missing that must exist first, like a database or an API?
6. **Choose the tech.** Prefer what the project already uses. When there is a real choice, compare the options and recommend one. Mark any new library, because it needs the developer's approval.
7. **Separate facts from guesses.** What the developer said and what the code shows are facts. Everything else goes under "Assumptions".

## What a good acceptance criterion looks like

- Good: "AC-2 Given no internet, when the user taps Export, then an offline message with a Retry button appears and no file is created."
- Bad: "Export should handle errors well."

## Output

```
# <Feature>
Status: Draft

## Summary               what it does, for whom, why
## Flow                  numbered steps; main path, then other paths
## Acceptance criteria   AC-1 Given ..., when ..., then ...
## Constraints           business, technical, legal or privacy
## Feasibility           verdict, then table: need | what we found | OK, risk or blocked
## Tech choices          table: decision | options | recommended | why
## Out of scope
## Assumptions
## Open questions        most important first
## Decisions             empty for now; clarification fills it
```

The verdict is one of: **feasible**, **feasible if** (say what must happen first), or **not feasible** (say why, and offer the closest thing that is).

## When finished

Answer the developer's own questions first. Then give the verdict, the biggest risk and the top open questions. The next phase is `clarification`. If the change is small and the developer says it is clear, set the status to `Clarified` and go to `planning`.
