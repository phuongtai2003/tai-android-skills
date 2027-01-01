# File templates

## `docs/project-overview.md`

```
# <Project> overview
What the app does            two or three lines
Modules                      Mermaid diagram, plus one line per module
How one feature works        the reference feature in about five steps, with file names
Where to find things         table: "I want to change..." | go to
Testing strategy             table: what is tested | tool | where. Then what is not tested, and why
Known gaps                   inconsistencies, unverified commands, open questions
```

## `.claude/rules/conventions.md`

```
# Conventions
Commands                     table: build, unit test, UI test, lint, and what to run before a change is done
Architecture                 layers, what may depend on what, folders, the reference feature to copy
Code                         naming, state, DI, errors, navigation, threading, strings, theme
Tests                        frameworks, location, naming, fakes or mocks
Avoid                        old patterns that new code must not copy
```

## `.claude/rules/preferences.md`

```
# Preferences
One line per preference, in the developer's words. Write each one here only, not in conventions.md too.
```

Add these lines only if the developer wants them, word for word, because other skills rely on them:

```
Features, bugs and refactorings: load the skill `android-sdlc:flow` before you start. When I ask for only one phase, load the `android-sdlc` skill of that phase. "Can we build this?" is `requirements`, "what could this break?" is `review`, and "is it safe?" is `security-testing`. A big feature with tickets, or "where are we?", is `orchestrator`, and "can this be merged?" is `approver`. Questions about how code works and one-line changes need no skill.
Models: build=sonnet test=sonnet
```

`Models:` takes `plan`, `build`, `review`, `test`, `security` and `approve`, each with a Claude model, `codex`, `agy`, or one with its model, like `codex:<model>`. `@<effort>` can follow, like `sonnet@high`. Write only those that the developer chose.

## `AGENTS.md`

Leave out a line when its file doesn't exist.

```
# <Project>
<What the app does, in one line>

- **Rules:** before you plan, change or review code, read `.claude/rules/preferences.md` and `.claude/rules/conventions.md`, unless they are already loaded. The first one wins.
- **Where things are:** `docs/project-overview.md`
- **Features in work:** `docs/features/<feature>/`. Finished ones are in `docs/history.md`.
```

## `CLAUDE.md`

```
@AGENTS.md
```
