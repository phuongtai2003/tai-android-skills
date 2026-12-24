# 21 · which skill a plain request loads

**Shows:** You don't have to remember skill names.  
**Starts from:** [01](01-explore.md), so the project rules exist.  
**Took us:** a few seconds each.

## Set up

```bash
scenarios/setup.sh 21
```

Then run the two commands that the script prints.

## Say

Start a new session for each line, and look at which skill Claude loads first.

| Say this | Skill |
|---|---|
| I just joined this project, get me up to speed and write down the rules | explore |
| PM wants users to export their expenses to CSV and share it. can we even do that in this app? | requirements |
| here's the export requirements file, what are we missing? ask me stuff until it's solid | clarification |
| i want the export screen to feel calm and a bit premium, help me decide the look | design |
| the budgets feature is huge, 5 screens and a new database. how should I cut it into PRs? | splitting |
| requirements for csv export are settled. write up how we'd build it so I can review before you code | planning |
| the plan for csv-export is approved, start building | implementation |
| csv export is done. prove that it works, I need screenshots for the PR | testing |
| is csv export safe to ship? could another app read or change anything? | security-testing |
| take this from idea to tested code: a total at the top of the expense list. plan with opus, build with sonnet | flow |
| why does ExpenseListViewModel use WhileSubscribed(5_000)? | none of ours |
| rename the string list_retry to list_try_again | none of ours |

## Check

- [ ] The right skill loads for the first ten.
- [ ] The last two are answered directly. A small question or a rename doesn't need a phase.

## Worth pointing out

If another skill you have installed does something similar, Claude may pick that one. Type the name, like `/android-sdlc:testing`, to be sure. We checked these lines against the skill descriptions, not in live sessions.
