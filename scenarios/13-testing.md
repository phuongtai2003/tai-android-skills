# 13 · testing

**Shows:** You get proof for every acceptance criterion, not just "it works".  
**Starts from:** [12](12-implementation.md), so the feature is built.  
**Took us:** about 1 to 2 minutes without a device, about 5 minutes with an emulator.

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
- [ ] Without a device, nothing the user taps is a PASS, and the verdict is "Not ready". The sample app can't render previews, so how the screens look isn't a PASS either.

## Worth pointing out

Try it both with and without an emulator. The honest "Not ready" is worth showing, and you get it with an emulator too: two of the UI tests have a mistake that nobody saw until they ran on one. The app itself shows the right numbers.
