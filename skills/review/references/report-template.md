# Template for `review.md`

```
# <Feature> review
Date, commit, compared with

## Verdict             Ready, or Not ready and why
## Safe because        the one fact, whether it holds, and how you know:
                       you ran it, you read it, or it is a guess
## Problems            "None found", or for each: what goes wrong for whom, file:line,
                       the criterion it breaks if there is one, the failing test or steps,
                       expected and actual, how to fix it
## Not proven          at most three, each with what would prove it
## Checked and fine    one line each
```

"Ready" means that no proven problem is open that this change caused.
