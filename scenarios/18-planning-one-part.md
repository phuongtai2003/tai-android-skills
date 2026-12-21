# 18 · planning, one part of a split feature

**Shows:** Each part of a big feature gets its own small plan.  
**Starts from:** [09](09-splitting-a-big-feature.md), so the feature is split into parts.  
**Took us:** about 1 minute.

## Set up

```bash
scenarios/setup.sh 18
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:planning Plan part 1 of budgets.
```

## Answer

Review the plan. Say "Approved" if you want to go on.

## Check

- [ ] `docs/features/budgets/plan-part-1.md` covers part 1 only.
- [ ] It names the new build plugin that needs your approval.
- [ ] It stops and waits for your review.

## Worth pointing out

Only part 1 is planned, because building it changes the code that part 2 starts from.
