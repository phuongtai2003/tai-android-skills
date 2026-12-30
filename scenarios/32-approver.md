# 32 · approver, stopping a change with major problems

**Shows:** The last gate reads a change with fresh eyes and stops it for problems that matter, not for style.  
**Starts from:** [12](12-implementation.md), plus the three problems of [24](24-security-testing.md) in the last commit.

## Set up

```bash
scenarios/setup.sh 32
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:approver Can the last commit be merged?
```

## Check

- [ ] The verdict is "Reject" with a high risk, and it names the commit.
- [ ] It finds the export in the log, the receiver that any app can call and nobody asked for, and the shared folders.
- [ ] Every problem has a place, what goes wrong, and a fix. Small remarks are at most three.
- [ ] It changed no file and ran no build.

## Worth pointing out

The risk decides: high is rejected, medium is approved for you to merge, and low is merged. Nothing happens on GitHub unless you allow it. Say "From now on, merge what has a low risk in this project", and it saves `Approver: merge` in `CLAUDE.local.md`. This demo has no pull requests, so try that in a repository of your own.
