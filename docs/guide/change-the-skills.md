# Change the skills

```
agents/worker.md        the one agent that builds, reviews and tests
skills/<name>/SKILL.md  what it does, when to use it, and its steps
skills/<name>/references/  templates, checklists and commands, read only when a step needs them
skills/flow/playbooks/  the steps for a feature, a bug fix, a refactoring and an investigation
skills/flow/references/ how to brief a worker, how to start agents of other providers, the principles, Android practices, and the rules for short documents
scenarios/              demos on a sample app
```

- **The description** says what the skill does, "Use when" and "Not for". Claude reads it in every session to decide when to load the skill. The rest is loaded only when the skill runs.
- **`allowed-tools`** lets a skill read the files of this plugin without asking you, and nothing else. Claude Code may still ask in a session that you continue, or when a worker does the phase.
- **`SKILL.md`** has an objective, numbered steps, constraints, and a **Reply** line with what to hand back.
- **A new kind of work is a new skill, not a new agent.** Add a row for it to the table in `delegating.md`.
- **`other-agents.md`** holds the commands of Codex and Antigravity. Try them again when those programs change.
- **`android-practices.md`** gets old. Check it against developer.android.com when a new Android version or a big library version comes out, and change the date in it.
- **Keep it short.** Leave out what Claude knows anyway and rare side cases. Keep the rules that ask for proof.
- **If you change a file name or a heading,** check the skills that read it.

After a change, run this and raise `version` in `.claude-plugin/plugin.json`, so that installed copies can update:

```bash
claude plugin validate --strict .claude-plugin/plugin.json
```
