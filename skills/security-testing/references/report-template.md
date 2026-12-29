# Report of a security test

In the chat, ready to paste into the pull request. **At most 300 words, the table included,** so that a reviewer reads it in a minute. Each reason and each thing to check by hand is a few words, not a paragraph. Nothing comes after it except the next step.

```
**Security: Ready**, or **Not ready:** why. Commit, device or "no device"

**Private data**          what the feature handles, and where it comes in, is kept and goes out. One or two lines
**Problems**              for each: must fix or should fix, new or already there (with the commit that added it),
                          file:line, how it can be misused, the fix
**Looks risky, is safe**  one line each, with the reason
**Checked**               the names of the checks that passed, in one line
**Not checked**           what nobody has checked yet, and who should
```

- **Must fix:** someone could realistically get at private data, money or an account, or act as the user.
- **Should fix:** it makes an attack easier, but does no harm by itself.

"Ready" means no open must-fix problem that this feature added or made worse. List older problems too, but let the developer decide when to fix them.
