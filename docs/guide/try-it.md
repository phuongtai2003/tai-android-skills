# Try it on your project

## On the sample app first

[scenarios/](../../scenarios/README.md) has 33 small demos: what to say, what to answer, and what you should see. One command prepares each of them, and you can run them in any order:

```bash
scenarios/setup.sh 19
```

Number 19 takes a small change through the phases one by one in a few minutes. Number 22 does the same with a single command. Number 28 shows how the lead gives the work to workers. Numbers 25, 26 and 27 fix a bug, refactor a class and review a risky change. Number 30 turns a big feature into tickets, and 32 checks a change before the merge. Number 33 uses agents of several providers.

## Then on a small feature you know

That way you can judge the results.

1. **Make a branch**, so everything is easy to throw away:
   ```bash
   git switch -c try-android-sdlc
   ```
2. **Start Claude Code** and teach it the project: `/android-sdlc:explore`. Read `.claude/rules/conventions.md` and correct what is wrong. Everything later depends on this file.
3. **Describe a small feature:** `/android-sdlc:flow <your idea>`. Answer its questions.
4. **Read the plan** when it stops. Ask for changes, then say "approved".
5. **Connect a device or start an emulator** before it tests. Without one, it can only prove how a screen looks, from a preview, and not what happens when you tap.
6. **Read the text for the pull request:** what passed, what didn't, and what nobody checked.

You can also run the phases one by one: `requirements`, `clarification`, `planning`, `implementation`, `testing`, `security-testing`. Start a new session between them if you want to check that the files alone carry enough information. They should.

**What to look for:** Do the rules match how your team really works? Were the questions worth asking? Could a teammate review the plan? Does the evidence convince you?
