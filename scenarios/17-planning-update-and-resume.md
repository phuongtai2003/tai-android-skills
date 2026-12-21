# 17 · planning update, then implementation resume

**Shows:** A changed requirement travels through the plan into the code.  
**Starts from:** [16](16-requirements-changing.md), so the requirements changed after the feature was built.  
**Took us:** about 3 minutes.

## Set up

```bash
scenarios/setup.sh 17
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:planning The requirements of expense-export changed after we built it. Update the plan.
```

Then:

```text
/android-sdlc:implementation Approved. Continue building.
```

## Answer

Read the new steps in the plan before you send the second message.

## Check

- [ ] Finished steps stay ticked. New steps are added for the change, and the status goes back to `Waiting for review`.
- [ ] After your approval it builds only the new steps.
- [ ] The exported file ends with a total row, and categories read Food, Travel, Home, Other.
- [ ] All unit tests pass, including the ones that had to change.

## Worth pointing out

Nothing is built twice. Compare the ticked and new steps in `plan.md`.
