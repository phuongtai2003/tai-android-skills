# Short documents

For every document and report that these skills write. The developer reads each line, and every worker reads it again.

1. **Say each thing once.** Point to it by its number or heading instead of copying it. A criterion is written in one place only.
2. **Write only what the code, a test or git can't say.** No retelling of existing code, no list of what you tried, no logs.
3. **One or two lines for each point.** Give a reason only when the reader might decide differently without it. No introduction, and no summary of what follows.
4. **Report the exceptions.** What passed fits in one line. The space goes to what failed, what nobody checked, and what the developer must decide. Short never means leaving one of these out.
5. **Leave out empty sections,** also when the template has them.
6. **Change the text, don't add to it.** What is overruled goes away. Git keeps the old version.

| Document | Words, at most |
|---|---|
| `requirements.md`, `plan.md` | 2,500. A small change needs about 300 |
| `design.md`, `project-overview.md` | 1,500 |
| `parts.md`, `conventions.md` | 1,000 |
| A report in the chat | 300. A reviewer reads it in a minute |

These are limits, not goals. Count once with `wc -w` before you hand a file over. If it is too long, cut what breaks a rule above. If nothing does, the part is too big, so split it.

| Instead of | Write |
|---|---|
| "AC-4 Given the user has opened the sheet on the current month, when they tap the next arrow, then nothing happens, because a future month can't be exported" | "**AC-4** The sheet never goes past the current month" |
| Twelve rows that say PASS | "AC-1 to AC-12 pass (`ExportViewModelTest`, `ExpenseCsvTest`)" |
