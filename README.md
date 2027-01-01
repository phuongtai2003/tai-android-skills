# Tai Android Skills

Thirteen [Claude Code](https://code.claude.com/docs) skills that take Android work from an idea to tested code. You approve the plan before anything is built, and you get proof instead of "it should work".

## Install

```bash
claude plugin marketplace add phuongtai2003/tai-android-skills
claude plugin install android-sdlc@tai-android-skills
```

To update, then restart Claude Code:

```bash
claude plugin marketplace update tai-android-skills
claude plugin update android-sdlc@tai-android-skills
```

Google's [Android CLI](https://developer.android.com/tools/agents/android-cli) is optional. With it, the skills can [show a screen without a device](docs/guide/how-it-works.md#with-the-android-cli).

## Use

Run `/android-sdlc:explore` once in your project. Then use `flow` for everything:

```text
/android-sdlc:flow Show the total of all expenses at the top of the list.
/android-sdlc:flow The Export button gets stuck when I close the sheet while it is exporting.
/android-sdlc:flow Move AddExpenseViewModel from LiveData to StateFlow. It must behave the same.
```

For a big feature or a whole project, use `orchestrator`. It agrees with you on the parts, creates a ticket for each, and works through them:

```text
/android-sdlc:orchestrator Monthly budgets for each category, with a warning at 80%.
/android-sdlc:orchestrator continue
/android-sdlc:orchestrator status
```

Your session is the lead: it plans, answers the workers' technical questions, asks you the rest, and checks. Fresh [workers](agents/worker.md) build, review and test. It stops for your questions, your approval, and nothing else.

You can choose who does each phase and [with how much effort](docs/guide/models.md), also agents of other providers such as Codex and Gemini:

```text
/android-sdlc:flow plan=codex@high build=sonnet test=agy security=agy approve=codex Show the total of all expenses.
```

## Skills

![The normal path of a feature: Explore, Requirements, Clarification, Planning, Implementation, Testing, Security testing, Done. Design and Splitting are optional before Planning, and Review is optional before Testing. Arrows go back to an earlier phase.](docs/flow.svg)

| Skill | What it does | You get |
|---|---|---|
| [orchestrator](skills/orchestrator/SKILL.md) | Coordinates a project: parts, tickets, order, and what needs you | Tickets, and a change ready to merge for each |
| [flow](skills/flow/SKILL.md) | Leads a feature, a bug fix, a refactoring or an investigation | The result and its proof |
| [explore](skills/explore/SKILL.md) | Learns your project and writes down its rules | `project-overview.md`, `.claude/rules/`, `AGENTS.md`, `CLAUDE.md` |
| [requirements](skills/requirements/SKILL.md) | Turns an idea into criteria, and checks if it can be built | `requirements.md` |
| [clarification](skills/clarification/SKILL.md) | Asks you what is still missing | The same file, `Clarified` |
| [design](skills/design/SKILL.md) | Optional: agrees on the look, from Figma, screenshots or a talk | `design.md` |
| [splitting](skills/splitting/SKILL.md) | Optional: cuts a big feature into parts | `parts.md` |
| [planning](skills/planning/SKILL.md) | Decides how it is built and tested | `plan.md`, for your approval |
| [implementation](skills/implementation/SKILL.md) | Builds the approved plan | Code and tests |
| [review](skills/review/SKILL.md) | Optional: tries to break a risky change | Text for the PR, a failing test for each problem |
| [testing](skills/testing/SKILL.md) | Proves each criterion | Text for the PR, screenshots |
| [security-testing](skills/security-testing/SKILL.md) | Looks for common security and privacy mistakes | Text for the PR |
| [approver](skills/approver/SKILL.md) | Rates the risk of a change before it is merged | Reject, approve, or merge, as far as you allow it |

Documents are [short on purpose](skills/flow/references/short-docs.md), and reports are no files.

## More

- [How it works](docs/guide/how-it-works.md), [models, agents and effort](docs/guide/models.md), and [a first run on your project](docs/guide/try-it.md)
- [33 small demos](scenarios/README.md) on a sample app
- [What has been tried](docs/guide/what-has-been-tried.md), and what nobody has run yet
- [Change the skills](docs/guide/change-the-skills.md)

AI can make mistakes. Read the plans, the code and the reports before you rely on them.

## Thanks

The text is our own. The ideas come from [pstack](https://github.com/cursor/plugins/tree/main/pstack) (MIT), [android/skills](https://github.com/android/skills) (Apache 2.0), [mobile-security-skills](https://github.com/dweinstein/mobile-security-skills) and [android-claude-skills](https://github.com/huuphuoc1396/android-claude-skills).
