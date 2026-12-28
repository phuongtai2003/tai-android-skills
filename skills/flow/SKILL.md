---
name: flow
description: Take Android work from the request to a proven result, stopping only for the developer's answers and approval. Use to find and fix a bug, to move, migrate or clean up code without changing what it does, to take a feature from idea to tested code, or to plan with one model and build with another. Not for questions or one-line changes.
argument-hint: "[plan=<model>] [build=<model>] [test=<model>] <idea, ticket, bug report, refactoring or feature name>"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Flow

Take one piece of work from the request to a proven result. The developer answers questions and approves. Everything in between runs by itself.

## Objective

Every step of the playbook is done, or skipped with a reason, and every claim in the final report has proof.

## Step 1: Pick a playbook

| The developer wants | Follow |
|---|---|
| New or changed behavior, or to finish a feature that is halfway | [playbooks/feature.md](playbooks/feature.md) |
| Something fixed that should work and doesn't | [playbooks/bug-fix.md](playbooks/bug-fix.md) |
| The same behavior, in better code | [playbooks/refactoring.md](playbooks/refactoring.md) |

Read only that one. If a request mixes two kinds, do them one after the other. A question or a one-line change needs no playbook.

## Step 2: Choose the models

| Input | What it runs |
|---|---|
| `plan=<model>` | requirements, clarification, design, splitting, planning, review |
| `build=<model>` | implementation, bug fixes, refactoring, security testing, and testing without `test` |
| `test=<model>` | testing |

Without a choice, use the `Models:` line in `.claude/rules/preferences.md` or `CLAUDE.local.md`. Without that, work right here.

For a phase with a chosen model, and always for review, follow [references/running-a-phase-in-an-agent.md](references/running-a-phase-in-an-agent.md).

## Step 3: Work through the playbook

Say in one or two lines what you understood: the goal, the playbook, and which model does what. Then make a task list with one task for each step, in the playbook's order, before you change anything. Some steps prove nothing when they come late.

## Constraints

- **Stop only for the developer's decisions:** a question only they can answer, a plan to approve, or something that can't be undone.
- **Try it before you ask.** Ask about what they want, not about what the code does.
- **After two failed fixes,** test what both took for granted before a third. If that fails too, stop and show what you know.
- **Don't repeat a slow check** when nothing changed since it passed.
- **Go on without a device.** A check that could not run is "not run", never a pass.
- **Leave git to the developer.**

**Reply:** what changed for the user of the app first, then what the playbook asks for. Say how you know each thing: you ran it, you read it, or it is a guess. Name the steps you skipped, which model ran what, and what still needs a device or a decision. If the developer corrected the same thing twice, offer to make it stick with `explore`.
