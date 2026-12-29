# Report of a review

In the chat, ready to paste into the pull request. **At most 300 words, the table included,** so that a reviewer reads it in a minute. Each reason and each thing to check by hand is a few words, not a paragraph. Nothing comes after it except the next step.

```
**Review: Ready**, or **Not ready:** why. Commit, and what it was compared with

**Safe because**      the one fact, whether it holds, and how you know: you ran it, you read it, or it is a guess
**Problems**          for each: what goes wrong for whom, file:line, the criterion it breaks,
                      the failing test or steps, expected and actual, the fix
**Not proven**        at most three, each with what would prove it
**Checked and fine**  one line for all
```

"Ready" means that no proven problem is open that this change caused.
