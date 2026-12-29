# Models

Your session is the lead. It plans and checks on its own model. The workers use that model too, unless you name another.

| Command | What it does |
|---|---|
| `/android-sdlc:flow build=sonnet <idea>` | Workers build, test and check security with Sonnet. The lead plans on the model of your session, and the review uses that one too |
| `/android-sdlc:flow build=opus test=sonnet <idea>` | The same, with a model of its own for testing |
| `/android-sdlc:implementation model=sonnet <feature>` | Builds with Sonnet |
| `/android-sdlc:review model=opus <feature>` | Reviews with Opus |
| `/android-sdlc:testing model=haiku <feature>` | Tests with Haiku |
| `/android-sdlc:security-testing model=opus <feature>` | Looks for security problems with Opus |

You can use `haiku`, `sonnet`, `opus` and `fable`, or say it in words.

**The model that plans** is the one you start with: `claude --model opus`, or `/model opus` in a session.

**Choose once for the workers.** Tell `explore` which models you like. It saves a line in your preferences that `flow` uses every time: `Models: build=sonnet test=sonnet`. Models in the command win over that line.

## Coming from version 0.6.0

`plan=<model>` is gone, because planning no longer runs in an agent. If you still use it, `flow` asks whether you want to switch with `/model` or go on. If only your `Models:` line has it, `flow` mentions it and goes on, until you remove it from the line.

## Good to know

- A worker can't talk to you directly, so the lead passes on its questions and checks its work.
- Give the lead a strong model. It decides the design, and it is the one that notices when a worker is wrong. Its session stays small, because builds and logs stay with the workers.
- Be careful with a small model for testing. When we tried Haiku, its first test report had four mistakes. The session found them and had them corrected.
