# 11 · planning

**Shows:** You review how the feature will be built while changes are still cheap.  
**Starts from:** [06](06-design-from-a-conversation.md), so requirements and design are ready.  
**Took us:** about 2 to 3 minutes.

## Set up

```bash
scenarios/setup.sh 11
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:planning Requirements and design for expense-export are settled. Write up how we'd build and test it so I can review before any code.
```

Then:

```text
Approved, with one change: negative totals should read -$5.00.
```

## Answer

Read the plan before you send the second message. That review is the point of this phase.

## Check

- [ ] `docs/features/expense-export/plan.md` has at most 2,500 words, and points to the criteria by number instead of copying them.
- [ ] The steps name real files, and every acceptance criterion has at least one test case.
- [ ] It lists what needs your approval, such as a new library.
- [ ] It writes no code. After your second message the status is `Approved`.

## Worth pointing out

Read the plan aloud, from top to bottom. It takes a few minutes, and nothing in it is said twice.
