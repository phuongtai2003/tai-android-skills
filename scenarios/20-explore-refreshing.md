# 20 · explore, refreshing its files

**Shows:** Rules go out of date. One request brings them back in line.  
**Starts from:** [01](01-explore.md), plus a commit that removes `LiveData` and adds Turbine.  
**Took us:** about 1 minute.

## Set up

```bash
scenarios/setup.sh 20
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:explore The project has changed since we wrote the rules. Bring them up to date.
```

## Answer

Nothing.

## Check

- [ ] `conventions.md` no longer says that `AddExpenseViewModel` uses `LiveData`, and it has a rule for Turbine.
- [ ] The solved problems are gone from "Known gaps" in the overview.
- [ ] `preferences.md` is unchanged. Those are your words.
- [ ] `AGENTS.md` and `CLAUDE.md` still only point to the rules.

## Worth pointing out

Look at the last commit with `git show --stat` first, then compare it with `git diff` afterwards.
