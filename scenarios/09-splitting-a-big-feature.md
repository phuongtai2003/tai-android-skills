# 09 · splitting, a big feature

**Shows:** A feature that is too big for one PR becomes a few parts that can each be merged.  
**Starts from:** [01](01-explore.md), plus finished requirements for a budgets feature.  
**Took us:** under 1 minute.

## Set up

```bash
scenarios/setup.sh 09
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:splitting The budgets feature is too big for one PR. I was thinking PR 1 all the database code, PR 2 all the screens, PR 3 notifications. What do you think?
```

## Answer

"Sounds good, go with your recommendation."

## Check

- [ ] It says what is wrong with your split and shows its own version next to it.
- [ ] Its parts go through all layers, so each one gives something you can see or test.
- [ ] `docs/features/budgets/parts.md` gives every acceptance criterion to exactly one part.

## Worth pointing out

It disagrees with you for a reason, and you still decide.
