# Report of a test

In the chat, ready to paste into the pull request. **At most 300 words, the table included,** so that a reviewer reads it in a minute. Each reason and each thing to check by hand is a few words, not a paragraph. Nothing comes after it except the next step.

```
**Testing: Ready**, or **Not ready:** why. Commit, device and Android version, or "no device"

table: AC | result | proof
**Tests**         how many passed, failed and were skipped, and what did not run
**Problems**      for each: steps, expected, actual, likely cause with file:line
**Not checked**   what nobody has checked yet, and how to do it by hand
```

- **The table:** criteria with the same result and the same kind of proof share a row, like "AC-1 to AC-5 | PASS | `ExportViewModelTest`". One that is not a PASS gets a row of its own, with the reason.
- **"Ready"** means that every criterion is PASS. Anything else is "Not ready", and the developer decides whether to accept it.
