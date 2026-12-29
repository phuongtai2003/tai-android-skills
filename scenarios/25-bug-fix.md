# 25 · flow, fixing a bug

**Shows:** A bug report becomes a failing test, a cause and a small fix, in that order.  
**Starts from:** [12](12-implementation.md), plus one bug that we put in on purpose. All unit tests pass.  
**Took us:** about two minutes with Sonnet.

## Set up

```bash
scenarios/setup.sh 25
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:flow The Export button gets stuck. I closed the sheet while it was still exporting, and when I opened it again the button just kept spinning. Only restarting the app helps.
```

## Answer

If it asks something: "Go with your recommendation." If it asks for a device: "I can't connect one."

## Check

- [ ] It starts by saying the problem in its own words and that it follows the bug fix playbook. It writes no requirements or plan.
- [ ] It sees the bug happen before it changes the app: a new test fails.
- [ ] The cause is in `onDismiss()` in `ExportViewModel.kt`. It stops the export, but the state still says that one is running. The button is only where you see it.
- [ ] The fix is a few lines, so the lead makes it itself, and the new test passes together with all others.
- [ ] The report shows the output of the failing and the passing test.

## Worth pointing out

A quick fix would be to reset the button when the sheet opens. That hides the bug: the state would still be wrong after closing. Ask your audience which fix they would have taken.
