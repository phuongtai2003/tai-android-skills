# 21 · which skill a plain request loads

**Shows:** With one line in the project's preferences, you don't have to remember skill names.  
**Starts from:** [12](12-implementation.md), so there is a finished feature, plus that one line in `.claude/rules/preferences.md`. `explore` adds it when you say yes.  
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
| PM wants a monthly budget with a warning at 80%. can we even do that in this app? | requirements |
| here's the export requirements file, what are we missing? ask me stuff until it's solid | clarification |
| i want the export screen to feel calm and a bit premium, help me decide the look | design |
| the budgets feature is huge, 5 screens and a new database. how should I cut it into PRs? | splitting |
| requirements for csv export are settled. write up how we'd build it so I can review before you code | planning |
| the plan for csv-export is approved, start building | implementation |
| csv export is done. prove that it works, I need screenshots for the PR | testing |
| is csv export safe to ship? could another app read or change anything? | security-testing |
| i changed how amounts are formatted, small diff. what could that break? | review |
| the export button gets stuck when I close the sheet too early, find out why and fix it | flow |
| move AddExpenseViewModel to StateFlow, behavior must stay the same | flow |
| take this from idea to tested code: a total at the top of the expense list. plan with opus, build with sonnet | flow |
| why does ExpenseListViewModel use WhileSubscribed(5_000)? | none of ours |
| rename the string list_retry to list_try_again | none of ours |

## Check

- [ ] The right skill loads for all but the last two.
- [ ] The last two are answered directly. A small question or a rename doesn't need a phase.

## Worth pointing out

The line in the preferences makes the difference. With it, all 15 requests did the right thing when we ran them in live sessions with Sonnet. Without the line, only one of the six we tried loaded its skill.

If another skill you have installed does something similar, Claude may pick that one. Type the name, like `/android-sdlc:testing`, to be sure.
