# 08 · design, from your own Figma file

**Shows:** A Figma frame becomes a design file that uses your app's own theme and components.  
**Starts from:** [05](05-clarification.md), so the requirements are clear.  
**Took us:** not measured.

## Set up

```bash
scenarios/setup.sh 08
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:design Use this Figma frame for expense-export: <link to your frame>
```

## Answer

Answer from your design. If Claude asks for access to Figma, allow it.

## Check

- [ ] `docs/features/expense-export/design.md` names the source and matches your frame.
- [ ] Colors and text styles are matched to the app's theme. Anything that doesn't fit is marked "new".
- [ ] It lists the states your frame doesn't show, such as empty and error.

## Worth pointing out

You need the Figma connector in Claude Code and a frame you may open. **We have not run this scenario ourselves yet.** If Claude can't open the link, it should ask for exported images instead; scenario 07 shows that path.
