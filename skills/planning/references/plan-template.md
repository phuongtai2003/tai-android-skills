# Template for `plan.md`

````
# <Feature> plan
Status: Waiting for review

One or two lines: what changes for the user.

## Criteria           the numbers that this plan completes, like "AC-1 to AC-5".
                      Without a requirements.md, the criteria themselves, one line each
## Approach           three to five lines: the shape, the code it copies, and why the other shape lost
## Signatures         new and changed types and functions, without their bodies
## Behavior           only what the criteria don't say: limits, order, double taps, cancel, cleanup
## Work packages      only with several pull requests or codebases
table: # | package | codebase | may change | depends on | done when
## Steps              with more than one pull request, a heading for each: ### Pull request 1: <what>
- [ ] 1. <what> (AC-1). `path/A.kt` (new), `path/B.kt`. Check: the fastest command that proves it
## Test cases
table: ID | covers | level | given / when / then | test file
## Decisions          choices you made that the developer may see differently
## Needs approval     new libraries, official Android skills to install, build or CI changes,
                      database migrations, anything hard to undo
## Risks              the one fact that makes this change safe and how to check it, then what could go wrong
## Checks
- [ ] Review          only if the change is risky
- [ ] Testing
- [ ] Security testing
````

- When every step has the same check, write it once above them.
- Add a Mermaid diagram only when more than three parts talk to each other and words would take longer.
- Number test cases `T-1`, `T-2` and so on. The `testing` phase reports against these numbers.
- "Checks" says how far the work is, so that a new session can go on. Each line gets the verdict, the date and the commit: `- [x] Testing: Ready, 29 December, 4a1b2c3`.
