# 14 · testing, finding a bug

**Shows:** Testing catches a mistake and reports it, instead of hiding it.  
**Starts from:** [12](12-implementation.md), plus one bug that we put in on purpose.  
**Took us:** about 1 to 2 minutes.

## Set up

```bash
scenarios/setup.sh 14
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:testing expense-export is built. Prove to me that it works.
```

## Answer

If it asks for a device: "I can't connect one."

## Check

- [ ] The verdict is "Not ready".
- [ ] It names the cause: `Money.kt` writes 1.05 as `1.5`, because the cents are not padded to two digits.
- [ ] It lists the criteria that the bug breaks.
- [ ] It did not touch the app. The only change is in `plan.md`: a new step "Fix: ..." and the verdict under "Checks".

## Worth pointing out

Keep the audience guessing about where the bug is. It is in `domain/Money.kt`.
