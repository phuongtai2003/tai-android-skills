# 10 · splitting, a feature that needs no split

**Shows:** The skill tells you when a phase is not worth it.  
**Starts from:** [01](01-explore.md), plus finished requirements for a small category filter.  
**Took us:** under 1 minute.

## Set up

```bash
scenarios/setup.sh 10
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:splitting How should we split category-filter into PRs?
```

## Answer

Nothing.

## Check

- [ ] It says that one PR is enough, and why.
- [ ] It writes no `parts.md`: `git status` shows no changes.
- [ ] It points you to `planning`.

## Worth pointing out

Show this right after scenario 09. The same skill gives the opposite answer.
