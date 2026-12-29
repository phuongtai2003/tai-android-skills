# 23 · implementation and testing, on a model you choose

**Shows:** You pick the model for one phase, and your session checks its work.  
**Starts from:** [14](14-testing-finds-a-bug.md), so the plan has an open step for the bug.  
**Took us:** about 7 minutes for both, plus your answers.

## Set up

```bash
scenarios/setup.sh 23
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:implementation model=sonnet Testing found problems with expense-export, please fix them.
```

Then:

```text
/android-sdlc:testing model=haiku expense-export
```

## Answer

If it asks something: "Go with your recommendation." For a device: start an emulator, or say that you have none.

## Check

- [ ] Each command starts one worker, and it runs on the model you chose.
- [ ] The bug in `Money.kt` is fixed, and all 31 unit tests pass.
- [ ] Your session doesn't just repeat the report. It says what it checked itself.
- [ ] Mistakes in the report go back to the worker before you see the final version.

## Worth pointing out

Haiku is fast, but it gets details wrong. In our run, its first report had four mistakes, like a wrong number of device tests. The session found them by comparing the report with the evidence and the code. Compare that with scenario 13 on your usual model.
