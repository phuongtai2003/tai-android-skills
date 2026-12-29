# 26 · flow, refactoring

**Shows:** The behavior is pinned with tests before any code moves.  
**Starts from:** [01](01-explore.md), so the project rules exist. They say that `AddExpenseViewModel` still uses the old `LiveData`.  
**Took us:** about three minutes with Sonnet.

## Set up

```bash
scenarios/setup.sh 26
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:flow Move AddExpenseViewModel from LiveData to StateFlow. It must behave the same.
```

## Answer

If it asks something: "Go with your recommendation."

## Check

- [ ] It says that it follows the refactoring playbook, and looks for everyone who uses the class.
- [ ] It gives the tests and the change to one worker, in that order.
- [ ] The worker writes tests for `AddExpenseViewModel` first, because there are none, and they pass on the old code. It may need a test library for that, and removes it again afterwards.
- [ ] After the change the same checks pass, and nothing uses `LiveData` any more.
- [ ] `conventions.md` no longer says that this class uses `LiveData`. Claude Code asks you before it changes a file in `.claude/`, so say yes.
- [ ] If it finds something else that is wrong, it only reports it.

## Worth pointing out

Look at the order in the report: tests on the old code, then the change. Tests written afterwards would only show what the new code does.
