# 16 · requirements, changing a requirement

**Shows:** Someone changes their mind after the feature is built.  
**Starts from:** [12](12-implementation.md), so the feature is built.  
**Took us:** under 1 minute.

## Set up

```bash
scenarios/setup.sh 16
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:requirements Accounting came back about expense-export, which we already built. They do want a total row at the bottom of the file after all: Total in the first column and the sum in the amount column. And write the categories as Food, Travel, Home, Other instead of capitals.
```

## Answer

Nothing.

## Check

- [ ] Only the parts that changed are edited. Existing criteria keep their numbers, and new ones get new numbers.
- [ ] The old decisions "No total row" and "Categories in capitals" are marked as overruled, so the file doesn't say two things.
- [ ] It lists what no longer matches: the plan, the code and a test.
- [ ] It changes no code.

## Worth pointing out

Both changes go against earlier decisions. `git diff` shows how they are handled.
