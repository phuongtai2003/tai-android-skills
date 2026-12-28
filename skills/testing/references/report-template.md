# Template for `test-report.md`

```
# <Feature> test report
Date, commit, device and Android version, or "no device"

## Verdict             Ready, or Not ready and why
## Criteria            table: AC | result | how it was checked | evidence (link)
## Test runs           table: command | passed | failed | not run
## Problems found      steps to reproduce, expected, actual, likely cause
## Not covered         what nobody has checked yet, and how to check it by hand
```

"Ready" means that every criterion is PASS. Anything else is "Not ready", and the developer decides whether to accept it.
