---
name: explore
description: Learn an Android project and write down its rules, so that every later session follows them. Use when someone is new to a project, wants project rules or a preference written down, or keeps correcting the same mistake. Not for a question about a single class or feature.
argument-hint: "[area to focus on, or a preference to add]"
allowed-tools: Read(/${CLAUDE_PLUGIN_ROOT}/**)
---

# Explore

Learn how this project is built and write it down as rules, so that new code looks like the code that is already here.

## Objective

| File | For | What it holds |
|---|---|---|
| `docs/project-overview.md` | People | What a newcomer needs to find their way |
| `.claude/rules/conventions.md` | AI | Short rules, loaded in every session |
| `.claude/rules/preferences.md` | AI | What the developer wants. Wins over the conventions |
| `AGENTS.md` | AI of every provider | What the app is, and where its rules are. Codex and Gemini load only this file |
| `CLAUDE.md` | Claude | One line that imports `AGENTS.md` |

Two cases are shorter:

- **A preference to add:** write it to `preferences.md` and stop.
- **The same mistake again:** follow [references/repeated-mistakes.md](references/repeated-mistakes.md).

## Step 1: Read

1. The docs and rules that already exist.
2. The Gradle files and version catalog: modules, SDK versions, main libraries. When the Android CLI is installed (see [android-cli.md](../testing/references/android-cli.md)), run `android info` and `android describe` to see the SDK path, CLI version, modules, variants and artifact paths.
3. One typical, recent feature, from the UI to the data. It becomes the reference feature that new code copies.
4. Several examples of each pattern: naming, packages, state, dependency injection, errors, navigation, tests. One example is not a convention.

## Step 2: Run the commands

Build, unit tests, lint. Write down the ones that work. If a build fails because an SDK component is missing, check `android sdk list` and note what is missing. Mark the others "not verified".

## Step 3: Ask what the code can't tell you

- The code does the same thing in two ways. Which one should new code follow?
- Which libraries, patterns or test styles do you want, or want to avoid?
- A folder holds more than about ten files side by side. Should new code group them into subfolders? Don't write "keep packages flat" as a rule only because the code looks like that today.
- Should Claude use `flow` by itself for features, bugs and refactorings?

Without an answer, use your best guess and mark the rule `(assumed)`. A guess goes only into `conventions.md`, never into `preferences.md`, because that file holds the developer's own words.

## Step 4: Write the files

Use [references/file-templates.md](references/file-templates.md), and keep them short as in [short-docs.md](../flow/references/short-docs.md). Update existing files instead of replacing them, and remove what is no longer true. In an `AGENTS.md` or `CLAUDE.md` that the project already has, keep every line and add only the pointers that are missing. Show the developer the rules and fix what they correct.

## Constraints

- **Only write what you saw.** Every rule can be checked. Good: "Each ViewModel exposes one `StateFlow<XxxUiState>`." Bad: "Follow clean architecture."
- **Name one reference feature to copy,** and an example file only for a rule that this feature doesn't show. If a test or a lint rule checks something, its name is enough.
- **Keep `conventions.md` under 100 lines, with one or two lines for each rule.** Every session loads it. Leave out what any good Android developer does.
- **Write each rule once,** in `.claude/rules/`. `AGENTS.md` and `CLAUDE.md` only point there.
- **Don't change code.** Old code that breaks a rule goes under "Known gaps".

**Reply:** the three to five rules that matter most, and everything marked `(assumed)`. For a new feature, the next phase is `requirements`.
