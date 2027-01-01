# 33 · flow, with agents of several providers

**Shows:** You choose who plans, builds, tests, checks security and approves. Your session briefs each one and checks its work.  
**Starts from:** [01](01-explore.md), so the project rules exist.  
**Took us:** about 9 minutes, plus your answers.

You need the [Codex CLI and the Antigravity CLI](../docs/guide/models.md), both signed in. With only one of them, use it for all phases.

## Set up

```bash
scenarios/setup.sh 33
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:flow plan=codex build=agy test=codex@low security=agy approve=codex Show how many expenses there are in the title of the list, like "Expenses (3)".
```

## Answer

- If it asks something: "Go with your recommendation."
- The plan is ready for review: read it, then say "Approved."
- If it asks for a device and you have none: "I can't connect one."

## Check

- [ ] It starts with who does what and with which effort: `low` for testing as you asked, `high` for planning, security and the approver, `medium` for building. It checks that both programs are signed in.
- [ ] Codex writes the plan. The lead says what it checked or corrected, and stops for your approval.
- [ ] Each phase runs on the agent you chose, and the end result names them.
- [ ] The last step is a verdict of the approver. Nothing is committed, so it can't be merged yet.
- [ ] `git status` shows no briefs, logs or answers of the agents.

## Worth pointing out

Try it with an agent that you don't have, like `build=grok`. It asks you before any work starts, instead of quietly using another.
