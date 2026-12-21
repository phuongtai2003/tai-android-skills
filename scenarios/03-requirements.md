# 03 · requirements

**Shows:** A rough idea becomes a clear description that people can check.  
**Starts from:** [01](01-explore.md), so the project rules exist.  
**Took us:** about 1 minute.

## Set up

```bash
scenarios/setup.sh 03
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:requirements Our users want to get their expenses out of the app. They pick a month, tap export, and get a CSV file they can share by email or Drive. Accountants open it in Excel. It must work without internet. Can we do that, and how?
```

## Answer

Nothing. Open points go into the file.

## Check

- [ ] `docs/features/expense-export/requirements.md` has numbered acceptance criteria that you can answer with yes or no.
- [ ] There is a verdict: feasible, feasible if, or not feasible.
- [ ] It found that the app keeps expenses in memory only, so there is nothing real to export after a restart.
- [ ] Open questions are listed, and guesses are kept apart from facts.

## Worth pointing out

Nobody mentioned the missing database, commas in titles, or formulas in Excel. It found them by reading the code.
