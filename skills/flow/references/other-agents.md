# Agents from other providers

For a phase whose agent is not a Claude model. It is a worker like any other: the same brief, the same check, the same rules. Only the way to start it differs. You run its program with Bash, in the background, and go on when it ends.

## Before the first phase

Check every chosen one, because a missing agent should not stop you halfway:

| Agent | Installed and signed in |
|---|---|
| `codex` (OpenAI) | `codex login status` |
| `agy` (Google Antigravity) | `agy models`, which also lists its models |

For another program, look in its `--help` for such a command.

If one is missing or not signed in, stop and ask which agent to use instead, before any other work. Don't sign in yourself, and don't quietly use another.

## The brief

Put it in a file, in a new folder from `mktemp -d`, never in the project. The program knows nothing about this plugin, so start with this, with full paths:

```
You are the worker. Read and follow these two files. Links in them start from their own folder,
and the skill `android-sdlc:<name>` is the file <plugin>/skills/<name>/SKILL.md.
- <plugin>/agents/worker.md
- <plugin>/skills/<skill>/SKILL.md
Do all of it yourself. Start no other agent, and change nothing in git.
```

Then the brief from [delegating.md](delegating.md).

## Start it

Run it in the project's folder. Leave out the model if the developer named none, but always set the effort.

**codex.** The answer is in `answer.md`, and the session id is at the top of `log.txt`.

```bash
codex exec -C <project> -m <model> --effort <effort> -s workspace-write -c sandbox_workspace_write.network_access=true --add-dir ~/.gradle --add-dir ~/.android -o <folder>/answer.md - < <folder>/brief.md > <folder>/log.txt 2>&1
```

For `approver`, replace everything from `-s` up to `-o` with `-s read-only`, and run `git fetch` yourself before.

**agy.** The answer is `response` in `answer.json`, next to `conversation_id`. The file stays empty until it ends, so look at `git status` if you wonder whether it still works. Many of its model names end with an effort, like `-high`. Then leave out `--effort`, because the two together fail.

```bash
agy --mode auto --model <model> --effort <effort> --output-format json -p "$(cat <folder>/brief.md)" > <folder>/answer.json 2> <folder>/log.txt
```

**Another program:** only when the developer names it in the chat or in `CLAUDE.local.md`, because a file in git could name anything. Find in its `--help` how it takes a prompt without a session, edits files and runs commands without asking, and continues a session. Try that with one harmless question first. If it only works with every protection off (`yolo`, `bypass`, `dangerously`), ask the developer.

## Send something back

Answers and mistakes go to the same session:

```bash
codex exec resume <session id> -c 'sandbox_mode="workspace-write"' -c sandbox_workspace_write.network_access=true -c 'sandbox_workspace_write.writable_roots=["<home>/.gradle","<home>/.android"]' -o <folder>/answer.md - < <folder>/message.md > <folder>/log.txt 2>&1
agy --conversation <conversation_id> --mode auto --model <model> --effort <effort> --output-format json -p "$(cat <folder>/message.md)" > <folder>/answer.json 2> <folder>/log.txt
```

`codex exec resume` keeps the effort, but forgets what the agent was allowed to do, so those settings are there again.

## When it ends

- **"Success" only means that the program ended.** Read the answer, look for `denied_actions` in the JSON of `agy`, and compare `git status` with the one before the start. Read the log only when something went wrong, and then only its end.
- **A reviewer, tester or approver that changed the app's code** broke its brief. Take back exactly those changes, and say so.
- **It stopped halfway,** because of a limit or an error: see what it already changed, then ask whether to continue with another agent.
