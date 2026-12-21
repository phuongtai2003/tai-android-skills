# 07 · design, from a screenshot

**Shows:** A picture of one happy screen becomes a design for all its states.  
**Starts from:** [05](05-clarification.md), plus a mockup in `mockups/export-sheet.png`.  
**Took us:** about 1 to 2 minutes, plus your answers.

## Set up

```bash
scenarios/setup.sh 07
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:design Here is the mockup for the export sheet: mockups/export-sheet.png. Turn it into a design for expense-export.
```

## Answer

"Your recommendations are fine. Keep the wording from the mockup."

## Check

- [ ] `docs/features/expense-export/design.md` keeps the texts from the picture, like "Export December".
- [ ] Sizes and colors read from the picture are marked `~`, because they are estimates.
- [ ] Colors are matched to the app's own theme.
- [ ] It adds what the picture doesn't show: exporting, nothing to export, error, and future months that can't be picked.

## Worth pointing out

Open the mockup first. It breaks a rule on purpose: its month buttons are a little lower than the 48dp that fingers need. See if the design says so.
