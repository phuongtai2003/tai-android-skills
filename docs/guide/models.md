# Models, agents and effort

Your session is the lead. Workers use its model too, unless you choose another one, or an agent of another provider, for a phase:

```text
/android-sdlc:flow plan=codex@high build=sonnet test=agy security=agy approve=codex <idea>
```

| Option | Phase | Without it |
|---|---|---|
| `plan` | Planning. The lead checks the plan and shows it to you | The lead plans |
| `build` | Implementation, bug fixes, refactoring | The model of your session |
| `review` | Review | The model of your session |
| `test` | Testing | The one of `build` |
| `security` | Security testing | The one of `build` |
| `approve` | [The approver](how-it-works.md#the-approver), as the last step | `flow` runs no approver |

| Agent | You need |
|---|---|
| `haiku`, `sonnet`, `opus`, `fable` | Nothing else |
| `codex`, or `codex:<model>` | The [Codex CLI](https://learn.chatgpt.com/docs/codex/cli), signed in |
| `agy`, or `agy:<model>` | The Antigravity CLI for Gemini, signed in. `agy models` lists its models |

**Effort** is how hard an agent thinks. Put it after the agent: `sonnet@high`, `codex:<model>@low`. Without it, the phase decides:

| Phase | Effort |
|---|---|
| Planning, review, security testing, approver | `high` |
| Building, testing | `medium` |

You can use `low`, `medium`, `high`, `xhigh` and `max`, as far as the model has them. An effort counts only for its own phase, also when another phase takes over the agent. More effort takes longer and uses more of your plan. The lead keeps the effort of your session.

You can also say it in words, and name another command line agent that you have installed. Claude then finds out how to run it.

**One phase alone** takes `model`: `/android-sdlc:testing model=haiku <feature>`, or `/android-sdlc:review model=codex@xhigh <feature>`. This works for `implementation`, `review`, `testing`, `security-testing` and `approver`.

**The lead** is the model you start with: `claude --model opus`, or `/model opus` in a session. Requirements, questions and the design always stay with it, because only the lead can talk to you.

**Choose once.** Tell `explore` who should do what. It saves a line in your preferences that `flow` and `orchestrator` use every time: `Models: build=sonnet@high test=agy approve=codex`. If your team shares `preferences.md`, put the line into `CLAUDE.local.md` instead. It wins over the shared one, and options in the command win over both.

## Good to know

- **Your code goes to the provider you choose,** and the work counts against your plan there.
- **Agents of other providers work in their own sandbox.** They can change the project, and Codex also Gradle's and Android's folders in your home. `approver` runs read-only with Codex. `agy` has no such mode that can still run commands, so the lead checks that nothing changed.
- **Every agent gets your project's rules.** They are in each brief. If you start Codex or Gemini yourself, `AGENTS.md` sends them there. `explore` writes that file.
- **A missing agent never gets replaced quietly.** The lead checks at the start, and asks you.
- **Let different providers build and approve.** They tend to make different mistakes.
- **Give the lead a strong model.** It is the one that notices when a worker is wrong. Its session stays small, because builds and logs stay with the workers.
- **Be careful with a small model for testing.** When we tried Haiku, its first test report had four mistakes. The session found them and had them corrected.
