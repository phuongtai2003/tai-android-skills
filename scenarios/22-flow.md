# 22 · flow, with a model for planning and one for building

**Shows:** One command takes an idea to tested, security-checked code. You only answer questions and approve the plan.  
**Starts from:** [01](01-explore.md), so the project rules exist.  
**Took us:** about 7 minutes, plus your answers. That was before security testing was part of the flow, so expect a few minutes more.

## Set up

```bash
scenarios/setup.sh 22
```

Then run the two commands that the script prints. Add `--model opus` to the second one, because your session does the planning.

## Say

```text
/android-sdlc:flow build=sonnet Show the total of all expenses at the top of the list.
```

## Answer

It stops twice. The questions differ a little each time.

- Questions about the feature: "Keep the total visible while scrolling. Hide it when there are no expenses. Same style as the rows. The rest is clear."
- The plan is ready for review: read it, then say "Approved." It may ask if tests that run on a device can have names without spaces. Say yes: Android 8 can't run names with spaces.
- If it asks for a device and you have none: "I can't connect one."

## Check

- [ ] It starts by telling you which model does what.
- [ ] It says in one line which phases it skips, and why.
- [ ] It asks its questions before it plans, and writes no code before you approve.
- [ ] `docs/features/` has the plan, and the requirements if there was something to clarify. There are no report files.
- [ ] The end result starts with the verdicts and says which model did what. Without a device, the verdict of testing is "Not ready".

## Worth pointing out

Stop the session after the plan, start a new one, and say `/android-sdlc:flow build=sonnet` with the name of the feature folder. It continues from the plan, because everything it needs is in the files.

Add `test=<agent>` to test with another one than the one that builds. [33](33-several-providers.md) shows every option. Leave them all out to run the workers on the model of your session.
