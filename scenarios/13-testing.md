# 13 · testing

**Shows:** You get proof for every acceptance criterion, not just "it works".  
**Starts from:** [12](12-implementation.md), so the feature is built.  
**Took us:** about 1 to 2 minutes without a device, longer with one.

## Set up

```bash
scenarios/setup.sh 13
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:testing expense-export is built. Prove to me that it works. I want evidence I can put in the PR.
```

## Answer

Start an emulator first if you have one. Otherwise say: "I can't connect a device."

## Check

- [ ] `docs/features/expense-export/test-report.md` gives each criterion a result: PASS, FAIL, INCONCLUSIVE or NOT RUN.
- [ ] `docs/features/expense-export/evidence/` holds what is behind the results: logs, and with a device also screenshots and videos.
- [ ] Without a device, nothing the user sees is a PASS, and the verdict is "Not ready".

## Worth pointing out

Try it both with and without an emulator. The honest "Not ready" is worth showing. **We have only run it without a device so far.**
