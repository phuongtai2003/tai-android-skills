# File templates

## `docs/project-overview.md`

```
# <Project> overview
What the app does            two or three lines
Modules                      Mermaid diagram, plus one line per module
Tech stack                   table: area | library | version
How one feature works        the reference feature, step by step, with file paths
Where to find things         table: "I want to change..." | go to
Known gaps                   inconsistencies, unverified commands, open questions
```

## `.claude/rules/conventions.md`

```
# Conventions
Commands                     build, unit test, UI test, lint
Architecture                 layers, what may depend on what, reference feature
Code                         naming, folders and packages, state, DI, errors, navigation, threading, strings, theme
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
Features, bugs and refactorings: load the skill `android-sdlc:flow` before you start. When I ask for only one phase, load the `android-sdlc` skill of that phase. "Can we build this?" is `requirements`, "what could this break?" is `review`, and "is it safe?" is `security-testing`. Questions about how code works and one-line changes need no skill.
Models: plan=opus build=sonnet test=sonnet
```
