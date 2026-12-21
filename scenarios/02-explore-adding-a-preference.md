# 02 · explore, adding one preference

**Shows:** One sentence from you becomes a rule for every later session.  
**Starts from:** [01](01-explore.md), so the project rules exist.  
**Took us:** under 1 minute.

## Set up

```bash
scenarios/setup.sh 02
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:explore From now on, always use Turbine for flow tests. Add that to the rules.
```

## Answer

If it asks who it is for: "The whole team."

## Check

- [ ] `git diff` shows one new line in `.claude/rules/preferences.md` and nothing else.
- [ ] It does not explore the whole project again.
- [ ] It mentions that Turbine is not a dependency of the project yet.

## Worth pointing out

Start a new session and ask "How do we test flows here?" The answer follows the new rule.
