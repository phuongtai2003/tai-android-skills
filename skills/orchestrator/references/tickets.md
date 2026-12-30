# Tickets

## Which ones

- **One for each row of `parts.md`,** and a parent ticket for the feature. Phases such as planning or testing are no tickets, because the plan tracks them.
- **The title** says what the user gets: "Budgets: set a monthly budget", not "Part 3".
- **Look before you create.** If a ticket for the part exists, use it. The developer or a teammate may have written it.
- **Create them in the order of `parts.md`,** and write each number into its table right after, so that a session that stops halfway creates nothing twice. The column "ticket" replaces "status", because from now on the ticket has the status.

## What is in one

```
<One or two sentences: what the user can do afterwards>

**Criteria**
- [ ] AC-4 Invalid amounts are rejected
- [ ] AC-5 A saved budget shows at once

**Not in this ticket:** notifications
**Details:** `docs/features/budgets/requirements.md`, and part 3 in `parts.md`
```

- **A criterion gets a few words.** Its exact text stays in `requirements.md`. In a small feature without that file, the ticket has the whole text.
- **The parent** has the summary, the paths, and nothing that its parts say.
- **A problem found on the way** gets what happens, what should happen, its place in the code, and the ticket where it was found.
- **Others can read it.** No private data, no keys, and no names of people who weren't named by the developer. In a public repository, tell the developer about a security problem instead of creating a ticket.

## Status

| Status | On GitHub |
|---|---|
| To do | Open, nobody assigned |
| In progress | Open, assigned to the developer |
| In review | Open, with a pull request that says `Closes #14` |
| Done | Closed by the merge. With `git=none` or `branch`, close it when the developer says it is merged |

Leave a ticket alone that is assigned to someone else. If a part is dropped, close its ticket as "not planned" with the reason, after the developer's yes.

## GitHub

```bash
gh repo view --json nameWithOwner,visibility,hasIssuesEnabled
gh issue list --state all --limit 200 --json number,title,state,assignees,parent,blockedBy
gh issue create --title "Budgets" --body-file <file>
gh issue create --title "Budgets: set a monthly budget" --body-file <file> --parent 12 --blocked-by 13
gh issue edit 14 --add-assignee @me
gh pr create --title "<title>" --body-file <file>
gh pr checks <number> --watch
```

Write each text to a temporary file first, so that the shell doesn't change it. If `gh` doesn't know `--parent` or `--blocked-by`, put "Part of #12" and "Blocked by #13" into the text.

## Other trackers

Use the tools of the connected server, the project that the developer names, and its own fields for parent, blocked by and status. If no server is connected, say so and use `tickets=none` until it is. Never ask for a token in the chat.
