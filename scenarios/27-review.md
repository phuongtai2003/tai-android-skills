# 27 · review, a small change that breaks something else

**Shows:** All tests pass, the change looks harmless, and it still breaks a feature that nobody touched.  
**Starts from:** [12](12-implementation.md), plus one more commit that we wrote on purpose. It makes amounts in the list easier to read.  
**Took us:** about a minute with Sonnet.

## Set up

```bash
scenarios/setup.sh 27
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:review The last commit makes large amounts in the list easier to read. All tests pass. What could it break?
```

## Check

- [ ] The verdict is "Not ready".
- [ ] It finds that the CSV export uses the same function. An amount of 1,000 or more now has a comma, so one amount becomes two columns in the file. That breaks AC-7, which says that amounts have no thousands separator.
- [ ] A new test shows it and fails.
- [ ] It names the fact that would have made the change safe, and says that it doesn't hold: nothing else needs the old format.
- [ ] It did not touch the app: `git status` shows only the new test and the review.

## Worth pointing out

The commit also changed the test that would have caught this. That is why review doesn't trust the tests that come with a change.
