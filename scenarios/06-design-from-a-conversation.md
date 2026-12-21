# 06 · design, from a conversation

**Shows:** There is no designer and no mockup. A mood becomes a design that can be built.  
**Starts from:** [05](05-clarification.md), so the requirements are clear.  
**Took us:** about 2 minutes, plus your answers.

## Set up

```bash
scenarios/setup.sh 06
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:design Let's do the look of expense-export. No Figma, I'll describe it: calm and a bit premium. It opens from the top bar of the list.
```

## Answer

Pick what you like. These answers lead to the design that later scenarios use:

- "A bottom sheet, with arrows to change the month."
- "Show the number of expenses and the total under the month."
- "Subtle motion, and a small spinner in the button."
- "For an empty month, show a note straight away and disable the button."
- "I like Apple Wallet, for the calm space and big numbers."

## Check

- [ ] You see simple text wireframes before `docs/features/expense-export/design.md` is finished.
- [ ] Each mood word became a rule with numbers, like spacing and animation time.
- [ ] Colors and text styles come from the app's own theme.
- [ ] Your answer about the empty month contradicts AC-10. It says so and updates `requirements.md`.

## Worth pointing out

The last point is a planted contradiction. The two files must agree, or the next phase builds the wrong thing.
