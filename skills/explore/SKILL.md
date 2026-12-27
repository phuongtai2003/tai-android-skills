---
name: explore
description: Learn an Android project and write down its rules (architecture, modules, tech stack, conventions, developer preferences) so every later session follows them. Use when someone is new to an Android project, asks how it is structured, wants project rules or conventions created or updated, or wants to record their own coding preferences.
argument-hint: "[area to focus on, or a preference to add]"
---

# Explore

## Purpose

Understand how this Android project is built, then write it down as rules. Later sessions read those rules, so new code looks like the code that is already here.

## End goals

| File | For | What it holds |
|---|---|---|
| `docs/project-overview.md` | People | What a newcomer needs to find their way around in ten minutes |
| `.claude/rules/conventions.md` | AI | Short rules, loaded in every session |
| `.claude/rules/preferences.md` | AI | What the developer wants. Wins when it disagrees with the conventions |

## How to do it

If the developer only wants to add a preference, write it to `preferences.md` and stop.

1. **Read what is already written.** README, CLAUDE.md, `.claude/rules/`, docs, lint and formatter config. Build on it. Update existing files instead of replacing them: look in the git history for what changed since, and remove what is no longer true. Don't repeat a rule that CLAUDE.md already has.
2. **Map the project.** From `settings.gradle(.kts)`, the build files and the version catalog: modules and how they depend on each other, min and target SDK, flavors, main libraries.
3. **Trace one real feature from screen to data.** Pick a typical, recent one. Follow it from UI to state holder to repository to API or database. Real code shows the architecture better than folder names do. This becomes the reference feature that new code copies.
4. **Find the conventions.** Look at naming, packages, UI state and events, dependency injection, error handling, navigation, threading, strings and theme, and tests. Check several examples before you call something a convention.
5. **Run the commands.** Try the build, unit test and lint commands. Write down the ones that work, with any setup they need. Mark the others "not verified" and say why.
6. **Ask the developer** only what the code can't tell you:
   - Where the code does the same thing in two ways, which one should new code follow?
   - What do they prefer or want to avoid (libraries, patterns, test style)?
   - Is a preference for the whole team, or only for them? Personal ones go in `CLAUDE.local.md`, which stays out of git.
7. **Write the files.** Show the developer the rules and fix what they correct. If nobody can answer a question from step 6, use your best guess and mark that rule `(assumed)`.
8. **Leave the code alone.** Old code that breaks a rule or preference goes under "Known gaps".

For an empty project there is nothing to trace. Ask for preferences and write those as the rules.

## What a good rule looks like

- **Easy to check, with an example file.**
  - Good: "Each ViewModel exposes one `StateFlow<XxxUiState>`. Example: `feature/login/LoginViewModel.kt`."
  - Bad: "Follow clean architecture."
- **Worth its space.** `conventions.md` is loaded in every session and by every agent, so keep it under 100 lines. Leave out anything a good Android developer would do anyway. Rules that matter only for some files, like how to run each end-to-end flow, go in their own file in `.claude/rules/` with `paths:` at the top. That file loads only when one of those files is read.
- **True today.** Describe what the code does. If an old pattern is being replaced, name both: which one to use and which one to avoid.

## Output

`docs/project-overview.md`

```
# <Project> overview
What the app does            two or three lines
Modules                      Mermaid diagram, plus one line per module
Tech stack                   table: area | library | version
How one feature works        the reference feature, step by step, with file paths
Where to find things         table: "I want to change..." | go to
Known gaps                   inconsistencies, unverified commands, open questions
```

`.claude/rules/conventions.md`

```
# Conventions
Commands                     build, unit test, UI test, lint
Architecture                 layers, what may depend on what, reference feature
Code                         naming, state, DI, errors, navigation, threading, strings, theme
Tests                        frameworks, location, naming, fakes or mocks
Avoid                        old patterns that new code must not copy
```

`.claude/rules/preferences.md`

```
# Preferences
One line per preference, in the developer's words. Write each one here only, not in conventions.md too.
```

## When finished

Tell the developer the three to five rules that matter most and anything marked `(assumed)`. The next phase for a new feature is `requirements`.
