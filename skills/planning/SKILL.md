---
name: planning
description: Write an implementation and test plan for an Android feature (architecture, sequence diagram, ordered steps with real file paths, test cases) for the developer to review before coding. Use after requirements are clear, when the developer asks how a feature will be built, wants a technical design or test plan, or is about to start a feature that touches more than a few files.
argument-hint: "[feature name, and part number if it was split]"
---

# Planning

## Purpose

Decide how the feature will be built and tested, and let the developer review it while changes are still cheap.

## End goals

`docs/features/<feature>/plan.md`, approved by the developer. If the feature was split, write one plan per part: `plan-part-1.md`, `plan-part-2.md` and so on.

Write no production code in this phase.

## How to do it

If the feature already has a plan, update it. Keep finished steps ticked, add new steps for what changed, and set the status back to `Waiting for review`.

1. **Read everything.** `requirements.md`, plus `design.md` and `parts.md` if they exist, and the project rules. If an open question would change the plan, settle it with the developer first.
2. **Read the code you will change.** Open the real files, find who calls them, and find the closest existing feature to copy. A plan based on guessed file names falls apart on the first step.
3. **Shape the solution.** What data flows through it, which layer owns what, how errors reach the user, what survives rotation and app kill. Follow the project's architecture. If you see two good ways, compare them briefly and pick one.
4. **Draw it.** One architecture diagram that marks what is new and what changes, and one sequence diagram for the main path including its most important failure. Use Mermaid. For a small change, leave out diagrams and sections that would tell the reader nothing new.
5. **Write the steps.** Each step is small, names its files, and leaves the project building with tests passing. A common order is domain, data, UI, then wiring.
6. **Write the test cases.** Every acceptance criterion gets at least one. Use the cheapest level that really proves it:
   - **unit** for logic and state
   - **UI** for what one screen shows and does
   - **e2e** for a full user flow through the running app
   - **manual** only for what code can't check, like opening a file in another program

   Check which of these can run here (test setup, device or emulator) and put what is missing under "Risks".
7. **List what needs approval:** new libraries, build or CI changes, database migrations, anything hard to undo.
8. **Ask for review.** Change the plan until the developer approves it, then set the status to `Approved`. Only the developer can approve.

## Output

````
# <Feature> plan
Status: Waiting for review

## Approach           three to five lines, and why this way
## Architecture       Mermaid flowchart; mark new and changed parts
## Main flow          Mermaid sequence diagram
## Data and API       key types and function signatures only
## Behavior           rules the diagrams don't show: limits, double taps, cancel, cleanup
## Steps
- [ ] 1. <what> (AC-1)
      Files: `path/A.kt` (new), `path/B.kt` (change)
      Check: the test or command that proves this step
## Test cases
table: ID | covers | level | given / when / then | test file
## Decisions to check choices you made that the developer may see differently
## Needs approval     what can't start without a yes, or "nothing"
## Risks              what could go wrong, and what we do about it
````

Number test cases `T-1`, `T-2` and so on. The `testing` phase reports against these numbers.

## When finished

Point the developer to the decisions most worth checking and ask for approval. The next phase is `implementation`.
