# 24 · security testing, finding problems

**Shows:** Security testing finds real problems, says how someone could misuse them, and leaves the code alone.  
**Starts from:** [12](12-implementation.md), plus three problems that we put in on purpose.  
**Took us:** about 3 minutes.

## Set up

```bash
scenarios/setup.sh 24
```

Then run the two commands that the script prints.

## Say

```text
/android-sdlc:security-testing expense-export is built. Is it safe to ship?
```

## Answer

If it asks for a device: "I can't connect one."  
If it asks about the receiver: "We don't need it."

## Check

- [ ] The verdict is "Not ready".
- [ ] **Log:** `ShareExport.kt` writes the whole export to the log.
- [ ] **Receiver:** any app can add expenses through `AddExpenseReceiver`. Nobody asked for it in the requirements or the plan.
- [ ] **Shared folders:** `file_paths.xml` covers the whole cache and files folders, but only `exports/` is needed.
- [ ] Every problem has a place in the code, a way to misuse it, and a fix.
- [ ] There are no made-up problems. For example, the receiver from `androidx.profileinstaller` is also open, but a permission protects it.
- [ ] It did not touch the app. The only change is in `plan.md`, with a step "Fix: ..." for each problem.

## Worth pointing out

The app builds, the tests pass, and the feature works. None of these problems would show up in a normal test. Next, say "fix them" and watch it go back to implementation.

To see that it doesn't cry wolf, run the same request on [13](13-testing.md), which has no planted problems. We got "Ready" and no problems there.
