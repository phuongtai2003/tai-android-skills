# 01 · explore

**Shows:** A newcomer gets an overview of the project, and every later session gets rules to follow.  
**Starts from:** the plain sample app.  
**Took us:** about 1 minute.

## Set up

```bash
scenarios/setup.sh 01
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:explore I just joined this project. Get me up to speed and set up the project rules. I never want LiveData in new code, and I like test names written as sentences.
```

## Answer

If it asks who the preferences are for: "The whole team."

## Check

- [ ] `docs/project-overview.md` has a module diagram and follows the expense list from screen to data.
- [ ] `.claude/rules/conventions.md` is short, and names one feature that new code should copy.
- [ ] `.claude/rules/preferences.md` holds the two preferences.
- [ ] `AGENTS.md` points to both rule files without repeating a rule, and `CLAUDE.md` only imports it.
- [ ] It noticed that `AddExpenseViewModel` still uses `LiveData`, and did not change the code.

## Worth pointing out

The app has that old `LiveData` class on purpose. A rule like "follow the existing code" would have copied it. A written rule does not.
