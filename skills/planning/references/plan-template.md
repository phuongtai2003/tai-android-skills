# Template for `plan.md`

````
# <Feature> plan
Status: Waiting for review

## Approach           three to five lines, why this way, and why the other shape lost
## Criteria           AC-1 ..., copied from requirements.md, only what this plan completes
## Architecture       Mermaid flowchart; mark new and changed parts
## Files              tree of the folders this changes; mark new files
## Main flow          Mermaid sequence diagram, with the most important failure
## Data and API       key types and function signatures only
## Behavior           rules the diagrams don't show: limits, double taps, cancel, cleanup
## Work packages      only with several pull requests or codebases
table: # | package | codebase | may change | depends on | done when
## Steps              with more than one pull request, a heading for each: ### Pull request 1: <what>
- [ ] 1. <what> (AC-1)
      Files: `path/A.kt` (new), `path/B.kt` (change)
      Check: the fastest command that proves this step
## Test cases
table: ID | covers | level | given / when / then | test file
## Decisions to check choices you made that the developer may see differently
## Needs approval     new libraries, official Android skills to install, build or CI changes,
                      database migrations, anything hard to undo, or "nothing"
## Risks              the one fact that makes this change safe and how to check it, then what could go wrong
````

- For a small change, leave out the diagrams and sections that tell the reader nothing new.
- Number test cases `T-1`, `T-2` and so on. The `testing` phase reports against these numbers.
- `requirements.md` stays the source of the criteria. When one changes there, copy it again.
