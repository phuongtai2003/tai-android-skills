# 15 · implementation, fixing what testing found

**Shows:** The loop back from testing to implementation.  
**Starts from:** [14](14-testing-finds-a-bug.md), so the plan has an open step for the bug.  
**Took us:** about 1 minute.

## Set up

```bash
scenarios/setup.sh 15
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:implementation Testing found problems with expense-export, please fix them.
```

## Answer

Nothing.

## Check

- [ ] It starts from the step "Fix: ..." in the plan, not from the first step.
- [ ] It fixes the cause in `Money.kt` and leaves the tests as they are.
- [ ] All unit tests pass again, and it tells you to run `testing` once more.

## Worth pointing out

Send "run testing again" as a next message to close the loop.
