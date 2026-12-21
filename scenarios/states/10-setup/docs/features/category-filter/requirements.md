# Category filter
Status: Clarified

## Summary
Users can show only the expenses of one category on the expense list, so they can quickly see what they spent on food or travel.

## Flow
1. Above the list the user sees chips: All, Food, Travel, Home, Other. All is selected.
2. They tap Food. Only food expenses stay in the list.
3. They tap All, or tap Food again, and see everything.

## Acceptance criteria
- AC-1 Given expenses in several categories, when the user taps Food, then only food expenses are shown.
- AC-2 Given Food is selected, when the user taps All or taps Food again, then all expenses are shown.
- AC-3 Given no travel expenses, when the user taps Travel, then "No expenses in this category" is shown and the chips stay visible.
- AC-4 Given Food is selected, when the device is rotated, then Food is still selected.

## Feasibility
Feasible. The list already has every expense and its category. No new data, screen or library is needed.

## Out of scope
Choosing several categories at once. Remembering the filter after the app is closed.

## Decisions
- One category at a time (developer).
- Uses the Material 3 filter chips that the project already has (from the code).
