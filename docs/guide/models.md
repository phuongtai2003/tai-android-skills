# Models

Leave a model out, and that phase uses the model of your session.

| Command | What it does |
|---|---|
| `/android-sdlc:flow plan=opus build=sonnet <idea>` | `plan` runs requirements to planning and the review, `build` runs implementation, testing and security testing |
| `/android-sdlc:flow plan=fable build=opus test=sonnet <idea>` | The same, with a model of its own for testing |
| `/android-sdlc:implementation model=sonnet <feature>` | Builds with Sonnet |
| `/android-sdlc:review model=opus <feature>` | Reviews with Opus |
| `/android-sdlc:testing model=haiku <feature>` | Tests with Haiku |
| `/android-sdlc:security-testing model=opus <feature>` | Looks for security problems with Opus |

You can use `haiku`, `sonnet`, `opus` and `fable`, or say it in words.

**Choose once.** Tell `explore` which models you like. It saves a line in your preferences that `flow` uses every time: `Models: plan=opus build=sonnet test=sonnet`. Models in the command win over that line.

## Good to know

- The chosen model works in a subagent. It can't talk to you directly, so your session passes on its questions and checks its work.
- For building, review, testing and security testing there is an agent in [agents/](../../agents) with only the tools it needs.
- Your own session mostly passes work on and checks it, so it doesn't need the strongest model. Its model is the one you pay for the longest.
- Be careful with a small model for testing. When we tried Haiku, its first test report had four mistakes. The session found them and had them corrected.
