# Running a phase in an agent

For a phase with a chosen model, and always for review, because whoever wrote the code doesn't see its mistakes. The models are `haiku`, `sonnet`, `opus` and `fable`. Without a choice, the agent runs on the model of this session. If a chosen one is not available, ask. Don't quietly use another.

| Phase | Agent | Check when it is back |
|---|---|---|
| implementation, bug fix, refactoring | `android-sdlc:builder`, one for the whole plan. Only when the plan has more than three pull requests, one for every two or three of them | The changed files against the plan, the numbers in `build/test-results/`, and the risky parts of the diff: stored data, security, money, deletes, and what differs from the plan. Run the unit tests yourself only when `testing` doesn't come next |
| review | `android-sdlc:reviewer` | Run the test behind each problem and read its line. Drop what doesn't hold, and say how many. Only tests and the report may have changed |
| testing | `android-sdlc:tester` | Every number, every screenshot behind a PASS, and the code behind every FAIL. Don't run the tests again |
| security testing | `android-sdlc:security-tester` | The code behind every problem and every PASS that matters |
| any other | a general agent | The file it wrote |

1. **Start a new agent for each phase, and wait for it.** Only testing and security testing run at the same time, because neither changes code. They must not share a device: without a second one, the security tester works without.
2. **Brief it with paths, not with retold files:** the goal, the project folder, the plan, which part is its own, the branch to compare with, and the developer's own words. Don't add checks that the plan doesn't name, because every one costs minutes in every agent. Don't tell a reviewer what you expect to find. Tell a general agent which skill to load, and to do the work itself.
3. **Pass its questions on.** It can't talk to the developer and must not guess. Ask them yourself, and send the answers to the same agent.
4. **Send mistakes back to the same agent,** and report only what you checked.
