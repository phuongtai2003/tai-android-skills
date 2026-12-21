# Budgets parts

## Overview

| Part | Goal | Depends on | Size | Status |
|---|---|---|---|---|
| 1. Save expenses in Room | Expenses survive an app restart | nothing | M | To do |
| 2. Budgets overview | A Budgets screen reachable from the list, with spent, budget and progress per category | 1 | L | To do |
| 3. Set a budget | Edit form to create or change a monthly budget | 2 | M | To do |
| 4. Budget notifications | Notify at 80% and 100%, handle denied permission, open Budgets from the notification | 2 (3 to try it by hand) | M | To do |

Order: 1, 2, then 3 and 4. Parts 3 and 4 touch different code and can be built at the same time. Part 4 needs part 3 only to try it by hand; its tests can add budgets directly.

Why not "all database, all screens, all notifications": a database-only PR changes nothing a user or reviewer can see, and a screens-only PR would mix the overview, the form and navigation in one large change. Each part below cuts through the layers it needs (a bit of database, a bit of UI), so you can run it after merging. The notifications PR from the original idea is kept as part 4.

## Part 1: Save expenses in Room
Goal:            Expenses are stored in a Room database instead of in memory.
Build:           Room dependency, expense entity and DAO, a Room-backed `ExpenseRepository`, wiring in `AppContainer`, the three sample expenses inserted on first run, a test for the repository, handling a database that fails to open (shows the existing list Error state).
Leave out:       Budget tables (part 2). Any new screen.
Touches:         `data/`, `core/AppContainer.kt`, `gradle/libs.versions.toml`, `app/build.gradle.kts`
Completes:       AC-1
Hidden by:       nothing to hide (the list looks the same as before)
Done when:       Run the app, kill it, reopen it, and the same expenses are shown. Unit tests pass.

## Part 2: Budgets overview
Goal:            The user can open a Budgets screen and see each category's spent, budget and progress.
Build:           Navigation Compose dependency and a minimal nav graph (list and Budgets), a "Budgets" entry on the expense list, the budget table in Room (one budget per category per month) and its repository in `domain`/`data`, a use case or ViewModel logic that adds up this month's spending per category, `feature/budgets` with the overview and the empty state with a "Set a budget" button, strings and test tags.
Leave out:       The edit form (the "Set a budget" button does nothing yet or is not shown), notifications.
Touches:         `domain/`, `data/`, `feature/budgets/`, `feature/list/` (entry point), `MainActivity`, `core/AppContainer.kt`
Completes:       AC-2, AC-3, AC-10 (AC-3 and AC-10 are checked by tests that insert budgets, because the form arrives in part 3)
Hidden by:       nothing to hide. Without the form the screen only shows the empty state in the app, which is fine to ship.
Done when:       The list has a Budgets entry that opens the empty state. Unit tests show the correct spent and left amounts, and that a new month starts at zero.
Note:            This is the largest part. If it passes about 400 changed lines, move the navigation setup into its own small PR before it.

## Part 3: Set a budget
Goal:            The user can create or change a category's monthly budget.
Build:           Edit form (amount field, validation, Save), ViewModel, saving through the budget repository, overview updating straight away, the "Set a budget" button and category rows opening the form.
Leave out:       Notifications.
Touches:         `feature/budgets/`, navigation graph, strings
Completes:       AC-4, AC-5
Hidden by:       nothing to hide
Done when:       In the app, set Food to 100.00 and it shows in the overview, also after a restart. Entering 0, a negative number or text disables Save and shows an error.

## Part 4: Budget notifications
Goal:            The user is told once when a category passes 80% and when it reaches 100%.
Build:           Check budgets after an expense is added, remember which warnings were already sent for the month, notification channel and notifications, `POST_NOTIFICATIONS` permission request, the banner on Budgets when permission is denied, tapping a notification opens Budgets.
Leave out:       Anything outside budgets (the add-expense screen is still not built, so the check runs from the repository or use case that saves an expense).
Touches:         `domain/`, `data/`, new notification code (`core/` or a `notifications` package), `AndroidManifest.xml`, `feature/budgets/` (banner)
Completes:       AC-6, AC-7, AC-8, AC-9
Hidden by:       It only does something once a budget exists, so no flag is needed. If the check is not yet called by a screen, it stays unlinked until an add-expense screen exists.
Done when:       Tests show one 80% and one 100% notification per category per month. On a device, a notification opens Budgets, and with permission denied nothing crashes and the banner shows.

## Check: every acceptance criterion has one part

| AC | Part |
|---|---|
| AC-1 | 1 |
| AC-2, AC-3, AC-10 | 2 |
| AC-4, AC-5 | 3 |
| AC-6, AC-7, AC-8, AC-9 | 4 |
