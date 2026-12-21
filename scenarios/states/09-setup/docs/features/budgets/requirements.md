# Budgets
Status: Clarified

## Summary
Users set a monthly budget per category, see how much is left, and get a notification when they pass 80% and 100%. Expenses and budgets are stored in a real database so they survive a restart.

## Flow
1. From the expense list the user opens Budgets and sees one row per category with spent, budget and a progress bar.
2. They tap a category, enter an amount and save.
3. When a new expense takes a category past 80% or 100% of its budget, a notification appears. Tapping it opens Budgets.
Other paths: no budgets yet, invalid amount, notifications denied, database fails to open.

## Acceptance criteria
- AC-1 Given expenses exist, when the app is killed and reopened, then the same expenses are shown.
- AC-2 Given no budgets, when the user opens Budgets, then an empty state with a "Set a budget" button appears.
- AC-3 Given a budget of 100.00 for Food and 42.50 spent this month, when Budgets opens, then Food shows 42.50 of 100.00 and 57.50 left.
- AC-4 Given the edit form, when the user enters 0, a negative number or text, then Save is disabled and an error is shown.
- AC-5 Given a valid amount, when the user saves, then the overview shows it straight away and still does after a restart.
- AC-6 Given Food is at 79%, when an expense takes it to 80% or more, then one "80% used" notification appears.
- AC-7 Given Food is under 100%, when an expense takes it to 100% or more, then one "Budget reached" notification appears.
- AC-8 Given notification permission is denied, when a limit is passed, then nothing crashes and Budgets shows a banner explaining how to turn notifications on.
- AC-9 Given a notification, when the user taps it, then Budgets opens.
- AC-10 Given a new month starts, when Budgets opens, then spent amounts start at zero and budgets stay the same.

## Tech choices
Room for storage (new library, approved). Navigation Compose for the new screens (new library, approved).

## Out of scope
Sync, sharing budgets, weekly budgets.

## Decisions
- One budget per category per month. Warnings are sent once per category per month.
