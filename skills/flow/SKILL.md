---
name: flow
description: Take an Android feature all the way from an idea to tested code by running the other phases in order (requirements, clarification, design, splitting, planning, implementation, testing, security testing), stopping only for the developer's answers and approval. Use when the developer wants the whole flow in one go, asks to take a feature from start to finish or through all remaining phases, or wants one model to plan and another to build and test.
argument-hint: "[plan=<model>] [build=<model>] <idea, ticket or feature name>"
---

# Flow

## Purpose

Run a whole feature in one go. The developer answers questions, approves the plan and reads the result. Everything in between runs by itself.

## End goals

- Every phase that ran left its usual files in `docs/features/<feature>/`.
- The developer answered the open questions and approved the plan.
- The test report has a result for every acceptance criterion, and the security report has no open must-fix problem.

## Models

| Input | Phases it runs |
|---|---|
| `plan=<model>` | requirements, clarification, design, splitting, planning |
| `build=<model>` | implementation, testing, security testing |

The names are `haiku`, `sonnet`, `opus` and `fable`. The developer can also say it in words, like "plan with opus, build with sonnet". When a model is not given, run those phases right here, with the model of this session.

If a model is not available, say so and ask. Don't quietly use another one.

## How to do it

1. **Read the input.** Take out the models. The rest is the idea or the name of a feature. Tell the developer in one line which model does what.
2. **Find the starting point.** Look in `docs/features/<feature>/` and start at the first line that fits. If the project has no `.claude/rules/conventions.md`, ask whether to run `explore` first.

   | What you find | Start with |
   |---|---|
   | No `requirements.md` | requirements |
   | Requirements are still `Draft` | clarification |
   | No plan, or it misses an acceptance criterion | design or splitting if still needed, else planning |
   | The plan is not `Approved` | the developer's review of the plan |
   | Steps without a tick, a test report with failures, or a security report with must-fix problems | implementation |
   | No test report, or it is older than the code | testing |
   | No security report, or it is older than the code | security testing |

   A step that only waits for a device doesn't count as open.
3. **Run each phase with its own skill.** Load the skill every time instead of working from memory. When it names the next phase, go on with that phase instead of waiting.
4. **Skip what isn't needed**, and say so in one line: clarification when the change is small and nothing important is open, design when nothing about the look is left to decide, splitting when it fits in one PR, security testing when only texts or looks changed.
5. **Stop only here:**
   - There are open questions. Only the developer can answer them.
   - The plan is ready for review. Show the decisions worth checking, and build nothing before the developer approves it. Then set its status to `Approved` yourself.
   - The plan turns out to be wrong in a big way.
   - A part of a split feature is ready. Let the developer review it, then plan the next part when they say so.
6. **Fix and test again.** When testing finds a failure, or security testing finds something that must be fixed, go back to implementation. Then run both again for what changed. If the same problem is still there after two rounds, stop and show what you know.
7. **Go on without a device.** "Not ready" only because no device was connected is not a failure. Run security testing anyway, and say at the end what still needs a device.

## Running a phase on another model

Do this only when the developer gave a model for the phase.

1. **Start a new subagent with that model** for each phase. The files carry what it needs, and a fresh tester has no reason to trust the builder. Give it the project folder, the feature, the skill to load, and the developer's own words and answers. Tell it to do the work itself, on the model it already has.
2. **Pass its questions on.** A subagent can't talk to the developer. Tell it not to guess or approve anything, but to end with its questions. Ask them yourself, then send the answers to the same subagent.
3. **Check what comes back.** Read the file it wrote. After implementation, look at the diff and run the unit tests with `--rerun`. After testing and security testing, compare the report with the evidence and the code. Send mistakes back to the same subagent. A report is not proof.

## When finished

Give the verdicts of the test report and the security report first, then every criterion that is not a PASS, every open security problem, and why. Add what was built, the files worth reading, which phases were skipped, and which model ran what. Leave git to the developer.
