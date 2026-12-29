# 29 · flow, a question that needs proof

**Shows:** A question gets an answer with proof, and the code stays as it was.  
**Starts from:** [12](12-implementation.md), so there is a finished CSV export.  
**Took us:** about a minute and a half with Sonnet.

## Set up

```bash
scenarios/setup.sh 29
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:flow Someone opens the export sheet just before midnight on the last day of a month, and taps Export after midnight. Which month ends up in the file? I need to be sure before I tell the customer.
```

## Check

- [ ] It says that it follows the investigation playbook, and writes no requirements or plan.
- [ ] The answer comes first: the month that the sheet was opened with. `onOpen()` in `ExportViewModel.kt` saves it, and `onExport()` uses the saved one.
- [ ] It proves that with a run, for example a test with a clock that moves past midnight, and shows the output.
- [ ] It says what it ran, what it only read, and what is a guess.
- [ ] `git status` is clean, or shows only a test that it offers to keep.

## Worth pointing out

A quick question needs none of this: just ask. Use the command when someone will act on the answer.
