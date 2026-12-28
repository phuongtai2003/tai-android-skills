# Template for `security-report.md`

```
# <Feature> security report
Date, commit, device or "no device"

## Verdict             Ready, or Not ready and why
## What needs protecting    the private data, and where it comes in, is kept and goes out
## Problems            "None found", or for each: must fix or should fix, new or already there (with the commit that added it), file:line, how it can be misused, the fix.
                       Then what looked risky but isn't, and why
## Checks              table: check | result | how it was checked
## Not covered         what nobody has checked yet, and who should
```

- **Must fix:** someone could realistically get at private data, money or an account, or act as the user.
- **Should fix:** it makes an attack easier, but does no harm by itself.

"Ready" means no open must-fix problem that this feature added or made worse. List older problems too, but let the developer decide when to fix them.
