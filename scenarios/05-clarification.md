# 05 · clarification

**Shows:** The holes in the requirements get closed with you, a few questions at a time.  
**Starts from:** [03](03-requirements.md), so there is a draft with open questions.  
**Took us:** about 2 minutes, plus your answers.

## Set up

```bash
scenarios/setup.sh 05
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:clarification Go through the expense-export requirements with me. What are we missing?
```

## Answer

The questions differ a little each time. These answers fit most of them:

- Storage: "Ship on the in-memory data now, the database comes later."
- Currency: "Always US dollars, written in the header."
- Separator: "Always a comma, our accountants are in the US."
- Columns: "Date, title, category and amount. No total row."
- Refunds: "Yes, amounts can be negative. Keep them as numbers."
- Then add a change of your own: "Don't offer future months."

## Check

- [ ] It asks at most four questions at a time. Each says why it matters and recommends an answer.
- [ ] Your answers are listed under "Decisions", and the criteria changed to match.
- [ ] The status went from `Draft` to `Clarified`.

## Worth pointing out

Run `git diff` afterwards. It shows exactly what your answers changed.
